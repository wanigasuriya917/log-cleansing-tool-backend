package com.sierra.log_cleansing_tool_backend.service.log_processing;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.DestinationRepository;
import com.sierra.log_cleansing_tool_backend.service.destination.DestinationService;
import com.sierra.log_cleansing_tool_backend.service.destination.LogService;
import com.sierra.log_cleansing_tool_backend.service.processing_logic.ProcessingLogicService;
import com.sierra.log_cleansing_tool_backend.service.source.ISourceService;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContexts;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestClientBuilder;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.*;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.Aggregations;
import org.elasticsearch.search.aggregations.bucket.terms.Terms;
import org.elasticsearch.search.aggregations.metrics.TopHits;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.net.ssl.SSLContext;
import java.util.*;

@Service
public class LogProcessingService<T> implements ILogProcessingService {

    private RestHighLevelClient client;

    @Autowired
    ISourceService sourceService;
    @Autowired
    private DestinationRepository destinationRepository;
    @Autowired
    private DestinationService destinationService;
    @Autowired
    private ProcessingLogicService processingLogicService;
    @Autowired
    private LogService logService;

    private static class QueryGroup {
        List<QueryBuilder> queries = new ArrayList<>();
        String currentOperator = "AND"; // Default operator
        boolean isGrouped = false;
    }

    @Autowired
    public LogProcessingService(ProcessingLogicService processingLogicService) {
        this.processingLogicService = processingLogicService;
    }

    /**
     * Processes aggregations from Elasticsearch based on index, start time, and end time.
     *
     * @param elasticSearchIndex The index to query.
     * @param startTime          The start time for filtering logs.
     * @param endTime            The end time for filtering logs.
     * @return ServiceResponseModal containing the processed aggregation results.
     */
    @Override
    public ServiceResponseModal processAggregations(String elasticSearchIndex,String uniqueFileNameInDestination, String startTime, String endTime) {
        ServiceResponseModal response = new ServiceResponseModal(true, null, null, "");
        try {
            // Define credentials
            String username = "elastic";
            String password = "SDrvZKv4JMAOSBCYKhHf";

            // Create credentials provider
            BasicCredentialsProvider credentialsProvider = new BasicCredentialsProvider();
            credentialsProvider.setCredentials(
                    AuthScope.ANY,
                    new UsernamePasswordCredentials(username, password)
            );

            // Create SSL context with custom trust strategy
            SSLContext sslContext = SSLContexts.custom()
                    .loadTrustMaterial((chain, authType) -> true)
                    .build();

            // Create HTTP client with SSL context
            CloseableHttpClient httpClient = HttpClients.custom()
                    .setSSLContext(sslContext)
                    .setSSLHostnameVerifier(NoopHostnameVerifier.INSTANCE)
                    .build();

            // Build RestHighLevelClient
            RestClientBuilder builder = RestClient.builder(new HttpHost("log-cleansing-elasticsearch.sierra-test.com", 443, "https"));
            builder.setHttpClientConfigCallback(httpClientBuilder -> httpClientBuilder.setDefaultCredentialsProvider(credentialsProvider));
            builder.setRequestConfigCallback(requestConfigBuilder ->
                    requestConfigBuilder.setConnectTimeout(5000).setSocketTimeout(60000));

            client = new RestHighLevelClient(builder);

            // Create a new search request for the specified Elasticsearch index and configure the builder
            SearchRequest searchRequest = new SearchRequest(elasticSearchIndex);
            SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();
            searchSourceBuilder.size(0);

            // Get Source
            ServiceResponseModal source = sourceService.getSources();
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

            JsonNode rootNode = objectMapper.valueToTree(source.getContent());
            JsonNode dataArray = rootNode.get("data");

            if (dataArray != null && dataArray.isArray() && dataArray.size() > 0) {
                JsonNode firstSource = dataArray.get(0);
                int sourceId = firstSource.has("id") ? firstSource.get("id").asInt() : 0;

                if (sourceId > 0) {
                    ServiceResponseModal executionLogic = destinationService.getExecutionLogicsForSource(sourceId, 1);
                    JsonNode executionLogicRoot = objectMapper.valueToTree(executionLogic.getContent());
                    JsonNode executionLogicDataArray = executionLogicRoot.get("data");

                    if (executionLogicDataArray != null && executionLogicDataArray.isArray() && executionLogicDataArray.size() > 0) {
                        JsonNode firstExecutionLogic = executionLogicDataArray.get(0);
                        int executionLogicId = firstExecutionLogic.has("id") ? firstExecutionLogic.get("id").asInt() : 0;

                        if (executionLogicId > 0) {
                            ServiceResponseModal processingLogics = processingLogicService.getProcessingLogicsByExecutionLogicId(executionLogicId);
                            JsonNode processingLogicsRoot = objectMapper.valueToTree(processingLogics.getContent());
                            JsonNode processingLogicsArray = processingLogicsRoot.get("data");

                            if (processingLogicsArray != null && processingLogicsArray.isArray()) {
                                System.out.println("----Processing Individual Logics----");
                                System.out.println("----Processing Logics array----" + processingLogicsArray);

                                // Build a boolean query from the processing logics retrieved
                                BoolQueryBuilder logicQuery = buildQueryFromProcessingLogics(processingLogicsArray);

                                // Create a range query to filter logs based on the timestamp
                                RangeQueryBuilder timestampRange = QueryBuilders.rangeQuery("@timestamp")
                                        .from(startTime)
                                        .to(endTime);

                                // Combine the boolean logic query with the timestamp range filter into a final boolean query
                                BoolQueryBuilder finalQuery = QueryBuilders.boolQuery()
                                        .must(logicQuery)
                                        .must(timestampRange);

                                System.out.println("----Final Query------" + finalQuery);

                                // Set the final query to the search source builder for execution
                                searchSourceBuilder.query(finalQuery);

                                // Define an aggregation to group log messages by the "normalized_message" field
                                searchSourceBuilder.aggregation(AggregationBuilders.terms("message_terms")
                                        .field("normalized_message")
                                        .minDocCount(1) // Minimum count of documents for a term to be included
                                        .subAggregation(
                                                AggregationBuilders.topHits("top_docs")
                                                        .size(1) // Retrieve only one document per bucket
                                                        .fetchSource(new String[]{"message"}, null) // Fetch only the "message" field from the results
                                        )
                                );

                                // Assign the search source configuration to the search request
                                searchRequest.source(searchSourceBuilder);

                                // Execute the search request using the Elasticsearch client
                                SearchResponse searchResponse = client.search(searchRequest, RequestOptions.DEFAULT);

                                System.out.println("Total Hits: " + searchResponse.getHits().getTotalHits().value);
                                System.out.println("Took: " + searchResponse.getTook().getMillis() + "ms");
                                System.out.println("Unique File Name: " + uniqueFileNameInDestination);

                                // Process the aggregation results from the response
//                                processAggregationResults(searchResponse);
                                List<Map<String, Object>> aggregationData = processAggregationResults(searchResponse);

                                // Get the original message from the aggregation results
                                if (aggregationData != null && !aggregationData.isEmpty()) {
                                    // Convert the results to string array for logging
                                    String[] logMessages = aggregationData.stream()
                                            .map(map -> {
                                                // Extract only the originalMessage field
                                                Object originalMsg = map.get("originalMessage");
                                                return originalMsg != null ? originalMsg.toString() : "";
                                            })
                                            .filter(msg -> !msg.isEmpty()) // Filter out any empty messages
                                            .toArray(String[]::new);

                                    // Print the string array that will be logged
                                    System.out.println("Log Messages to be written:");
                                    for (String message : logMessages) {
                                        System.out.println(message);
                                    }
                                    // Log the aggregation results
                                    logService.writeToLogFile(uniqueFileNameInDestination, logMessages);
                                }
//                                response.setStatus(true);
//                                response.setErrorCode(String.valueOf(ErrorCode.NO_ERROR.getCode()));
//                                response.setMessage(ErrorCode.NO_ERROR.getMessage());
//                                response.setContent(aggregationData);
                                return new ServiceResponseModal(true, aggregationData, String.valueOf(ErrorCode.NO_ERROR.getCode()), ErrorCode.NO_ERROR.getMessage());
//                                return response;

                            } else {
                                System.out.println("No processing logics data found.");
                            }
                        } else {
                            System.out.println("Invalid execution logic ID.");
                        }
                    } else {
                        System.out.println("No execution logics found for source.");
                    }
                } else {
                    System.out.println("Invalid source ID.");
                }
            } else {
                System.out.println("No sources found in response.");
            }

        } catch (Exception e) {
            System.err.println("Failed to initialize Elasticsearch client: " + e.getMessage());
            e.printStackTrace();
        }
//        return null;
        return response;
    }

    private BoolQueryBuilder buildQueryFromProcessingLogics(JsonNode processingLogicsArray) {
        List<QueryGroup> queryGroups = new ArrayList<>();
        Stack<QueryGroup> groupStack = new Stack<>();
        QueryGroup currentGroup = new QueryGroup();

        // Iterate through each processing logic item in the array
        for (JsonNode processingLogic : processingLogicsArray) {
            if (processingLogic.has("processingLogicSymbol") && !processingLogic.get("processingLogicSymbol").isNull()) {
                JsonNode symbolNode = processingLogic.get("processingLogicSymbol").get("symbol");
                if (symbolNode != null && !symbolNode.isNull()) {
                    String symbol = symbolNode.asText();
                    System.out.println("Processing Logic Symbol: " + symbol);

                    // Handle different symbols (operators) and update current group
                    switch (symbol) {
                        case "(":
                            // Start a new group when encountering "("
                            groupStack.push(currentGroup); // Save the current group to the stack
                            currentGroup = new QueryGroup(); // Create a new group
                            currentGroup.isGrouped = true; // Mark it as a grouped query
                            break;
                        case ")":
                            // End the current group when encountering ")"
                            if (!groupStack.isEmpty()) {
                                QueryGroup parentGroup = groupStack.pop(); // Pop the parent group from the stack
                                if (!currentGroup.queries.isEmpty()) {
                                    // Add the completed group's queries to the parent group
                                    parentGroup.queries.add(buildBoolQueryFromGroup(currentGroup)); // Set the current group back to the parent
                                }
                                currentGroup = parentGroup;
                            }
                            break;
                        case "AND":
                        case "OR":
                            // Set the current operator (AND or OR) for combining queries
                            currentGroup.currentOperator = symbol;
                            break;
                    }
                }
            } else if (processingLogic.has("logFilter") && !processingLogic.get("logFilter").isNull()) {
                JsonNode logFilter = processingLogic.get("logFilter");
                if (isValidFilterCondition(logFilter)) {
                    String logString = logFilter.get("logString").asText();
                    String logFilterExactLike = logFilter.get("exactLike").get("code").asText();
                    if(logFilterExactLike.equals("EXACT")) {
                        // Create a wildcard query for the "message.keyword" field using the log filter string
                        WildcardQueryBuilder wildcard = QueryBuilders.wildcardQuery("message.keyword", "*" + logString + "*");
                        currentGroup.queries.add(wildcard); // Add the wildcard query to the current group
                        System.out.println("log filter string " + logString);
                        System.out.println("log filter ExactLike " + logFilterExactLike);
                        System.out.println("Wild Card Query " + wildcard);
                    } else if (logFilterExactLike.equals("LIKE")) {
                        WildcardQueryBuilder wildcard = QueryBuilders.wildcardQuery("message", "*" + logString + "*");
                        currentGroup.queries.add(wildcard); // Add the wildcard query to the current group
                        System.out.println("log filter string " + logString);
                        System.out.println("log filter ExactLike " + logFilterExactLike);
                        System.out.println("Wild Card Query " + wildcard);
                    }
//                    WildcardQueryBuilder wildcard = QueryBuilders.wildcardQuery("message.keyword", "*" + logString + "*");
//                    currentGroup.queries.add(wildcard); // Add the wildcard query to the current group
//                    System.out.println("log filter string " + logString);
//                    System.out.println("log filter ExactLike " + logFilterExactLike);
//                    System.out.println("Wild Card Query " + wildcard);
                    
                }
            }
        }

        // Add last group if not empty
        if (!currentGroup.queries.isEmpty()) {
            queryGroups.add(currentGroup);
        }

        // Create a new BoolQueryBuilder which will represent the final query
        BoolQueryBuilder finalQuery = QueryBuilders.boolQuery();
        // Iterate through each query group in the list of query groups and build a boolean query
        // from the group and add it to the final query using the 'must' clause
        for (QueryGroup group : queryGroups) {
            finalQuery.must(buildBoolQueryFromGroup(group));
        }

        return finalQuery;
    }

    // Method to build a BoolQueryBuilder from a QueryGroup object
    private BoolQueryBuilder buildBoolQueryFromGroup(QueryGroup group) {
        BoolQueryBuilder boolQuery = QueryBuilders.boolQuery();
        // If the current operator is "AND", all conditions in the group must be satisfied
        // Add to must or should queries accordingly
        if ("AND".equals(group.currentOperator)) {
            for (QueryBuilder query : group.queries) {
                boolQuery.must(query);
            }
        } else { // Default to "OR" if the operator is not "AND"
            for (QueryBuilder query : group.queries) {
                boolQuery.should(query);
            }
            boolQuery.minimumShouldMatch(1);
        }
        return boolQuery;
    }

    private boolean isValidFilterCondition(JsonNode logFilter) {
        String filterTypeCode = logFilter.get("filterType").get("code").asText();
        String exactLikeCode = logFilter.get("exactLike").get("code").asText();
        String includeExcludeCode = logFilter.get("includeExclude").get("code").asText();

        return filterTypeCode.equals("KEYWORD_FILTER") &&
                exactLikeCode.equals("EXACT") &&
                includeExcludeCode.equals("INCLUDE");
    }

    private static String alterMessage(String message) {
        return message.replace(" type=", " apple=");
    }

    private List<Map<String, Object>> processAggregationResults(SearchResponse searchResponse) {
        List<Map<String, Object>> results = new ArrayList<>();
        Aggregations aggregations = searchResponse.getAggregations();
        if (aggregations != null) {
            Terms messageTerms = aggregations.get("message_terms");
            if (messageTerms != null) {
                for (Terms.Bucket bucket : messageTerms.getBuckets()) {
                    Map<String, Object> entry = new HashMap<>();
                    String key = bucket.getKeyAsString();
                    long count = bucket.getDocCount();
                    entry.put("key", key);
                    entry.put("count", count);

                    TopHits topHits = bucket.getAggregations().get("top_docs");
                    for (SearchHit hit : topHits.getHits().getHits()) {
                        String message = (String) hit.getSourceAsMap().get("message");
                        entry.put("originalMessage", message);
                        entry.put("modifiedMessage", alterMessage(message));
                    }
                    results.add(entry);
                }
            }
        }
        System.out.println("Results returning: " + results);
        return results;
    }
}