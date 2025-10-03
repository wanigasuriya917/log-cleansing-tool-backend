package com.sierra.log_cleansing_tool_backend.controller.test;

import com.sierra.log_cleansing_tool_backend.models.api_request_models.test.JTestQueryRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.execution.JExecutionListRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.destination.LogService;
import com.sierra.log_cleansing_tool_backend.service.log_processing.ILogProcessingService;
import com.sierra.log_cleansing_tool_backend.service.log_processing.LogProcessingUpperService;
import com.sierra.log_cleansing_tool_backend.service.source.ISourceService;
import com.sierra.log_cleansing_tool_backend.service.execution.IExecutionService;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.QueryStringParser;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContexts;
import org.elasticsearch.action.search.*;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.core.TimeValue;
import org.elasticsearch.index.query.*;
import org.elasticsearch.script.Script;
import org.elasticsearch.script.ScriptType;
import org.elasticsearch.search.Scroll;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.Aggregations;
import org.elasticsearch.search.aggregations.bucket.terms.Terms;
import org.elasticsearch.search.aggregations.metrics.TopHits;
import org.elasticsearch.search.fetch.subphase.FetchSourceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import org.elasticsearch.action.get.GetRequest;
import org.elasticsearch.action.get.GetResponse;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.RestClientBuilder;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.Request;
import org.elasticsearch.search.builder.SearchSourceBuilder;

import javax.net.ssl.SSLContext;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    private static RestHighLevelClient client;

    @Autowired
    ILogProcessingService logProcessingService;
    @Autowired
    private LogProcessingUpperService logProcessingUpperService;
    @Autowired
    private ISourceService sourceService;
    @Autowired
    private IExecutionService executionService;

    /**
     * Initialize Elasticsearch client
     */
    private void initializeElasticsearchClient() throws Exception {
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
                .loadTrustMaterial((chain, authType) -> true) // Accept all certificates (for testing only)
                .build();

        // Create HTTP client with SSL context
        CloseableHttpClient httpClient = HttpClients.custom()
                .setSSLContext(sslContext)
                .setSSLHostnameVerifier(NoopHostnameVerifier.INSTANCE) // Skip hostname verification (for testing only)
                .build();

        // Build RestHighLevelClient
        RestClientBuilder builder = RestClient.builder(new HttpHost("log-cleansing-elasticsearch.sierra-test.com", 443, "https"));
        builder.setHttpClientConfigCallback(httpClientBuilder -> httpClientBuilder.setDefaultCredentialsProvider(credentialsProvider));

        builder.setRequestConfigCallback(requestConfigBuilder ->
                requestConfigBuilder.setConnectTimeout(5000).setSocketTimeout(60000));

        client = new RestHighLevelClient(builder);
    }

    @GetMapping("/v1/test1")
    public ResponseEntity<Map<String, Object>> test1() {
        // Initialize the client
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

//            // Create HTTP client with authentication
//            CloseableHttpClient httpClient = HttpClients.custom()
//                    .setDefaultCredentialsProvider(credentialsProvider)
//                    .build();


            // Create SSL context with custom trust strategy
            SSLContext sslContext = SSLContexts.custom()
                    .loadTrustMaterial((chain, authType) -> true) // Accept all certificates (for testing only)
                    .build();

            // Create HTTP client with SSL context
            CloseableHttpClient httpClient = HttpClients.custom()
                    .setSSLContext(sslContext)
                    .setSSLHostnameVerifier(NoopHostnameVerifier.INSTANCE) // Skip hostname verification (for testing only)
                    .build();

            // Build RestHighLevelClient
//            RestClientBuilder builder = RestClient.builder(new HttpHost("152.42.222.247", 9200, "https"));
            RestClientBuilder builder = RestClient.builder(new HttpHost("log-cleansing-elasticsearch.sierra-test.com", 443, "https"));
            builder.setHttpClientConfigCallback(httpClientBuilder -> httpClientBuilder.setDefaultCredentialsProvider(credentialsProvider));

            builder.setRequestConfigCallback(requestConfigBuilder ->
                    requestConfigBuilder.setConnectTimeout(5000).setSocketTimeout(60000));

            client = new RestHighLevelClient(builder);
//            searchDocuments("filebeat-*");
            searchDocuments("logs-*");
//            searchDocuments2("logs-*");

        } catch (Exception e) {
            System.err.println("Failed to initialize Elasticsearch client: " + e.getMessage());
            e.printStackTrace();
        }

        return JsonUtil.generateResponseEntity(true, String.valueOf(60000), "done!", null);

//        try {
//            ServiceResponseModal response = filterTypeService.getFilterTypes();
//            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
//        } catch (Exception ex) {
//            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
//        }
    }


    private static void getDocumentById(String index, String id) throws IOException {
        GetRequest getRequest = new GetRequest(index, id);
        GetResponse getResponse = client.get(getRequest, RequestOptions.DEFAULT);

        System.out.println("Document: " + getResponse.getSourceAsString());
    }

    private static void searchDocuments(String index) throws IOException {

        try {
            // Define the search request for your index
            SearchRequest searchRequest = new SearchRequest(index);
            SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();

            // Set size to 0 to exclude main hits
            searchSourceBuilder.size(0);


// Build the wildcard queries
// Match `message.keyword` containing `*srcip=112*`
            WildcardQueryBuilder srcipWildcard = QueryBuilders.wildcardQuery("message.keyword", "*srcip=112*");


// Match `message.keyword` containing `*dstip=203*`
            WildcardQueryBuilder dstipWildcard = QueryBuilders.wildcardQuery("message.keyword", "*dstip=203*");

// Match `message.keyword` containing `*action=close*`
            WildcardQueryBuilder actionWildcard = QueryBuilders.wildcardQuery("message.keyword", "*action=close*");


// Combine `dstipWildcard` and `actionWildcard` with `OR` logic
            BoolQueryBuilder shouldQuery = QueryBuilders.boolQuery()
                    .should(dstipWildcard)
                    .should(actionWildcard)
                    .minimumShouldMatch(1); // Ensure at least one condition matches

// Combine `srcipWildcard` with the `shouldQuery` using `AND` logic
            BoolQueryBuilder mustQuery = QueryBuilders.boolQuery()
                    .must(srcipWildcard)
                    .must(shouldQuery);

            // Build the 'must' conditions, entire phrase is matched in the field
            mustQuery.must(new MatchPhraseQueryBuilder("message", "srcip=112.135.209.155"));

            // Define the range query for the `@timestamp` field
            String startTime = "2025-01-01T00:00:00";
            String endTime = "2025-01-31T23:59:59";
            RangeQueryBuilder timestampRange = QueryBuilders.rangeQuery("@timestamp")
                    .from(startTime)
                    .to(endTime);

// Combine the `mustQuery` with the timestamp range query
            BoolQueryBuilder finalQuery = QueryBuilders.boolQuery()
                    .must(mustQuery)
                    .must(timestampRange);

            // Set the combined query
            searchSourceBuilder.query(finalQuery);

            System.out.println("Query  " + finalQuery);

            // Add a terms aggregation to group by "normalized_message" and count duplicates
            searchSourceBuilder.aggregation(AggregationBuilders.terms("message_terms")
                    .field("normalized_message")
                    .minDocCount(1) // Minimum count of documents for a term to be included
                    .subAggregation(
                            AggregationBuilders.topHits("top_docs")
                                    .size(1) // Number of hits to retrieve per bucket
                                    .fetchSource(new String[]{"message"}, null)
                    )
            );

            // Set the search source (query) for the request
            searchRequest.source(searchSourceBuilder);

            // Execute the search request
            SearchResponse searchResponse = client.search(searchRequest, RequestOptions.DEFAULT);

            // Process only the aggregations
            processAggregations(searchResponse, "unique_file_name1");

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                client.close(); // Always close the client when done
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Search documents using a dynamic query string
     */
    private static void searchDocumentsWithQueryString(String index, String queryString, String startTime, String endTime, String fileName) throws IOException {
        try {
            // Define the search request for your index
            SearchRequest searchRequest = new SearchRequest(index);
            SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();

            // Set size to 0 to exclude main hits
            searchSourceBuilder.size(0);

            // Parse the query string to create dynamic wildcard queries
            BoolQueryBuilder dynamicQuery = QueryStringParser.parseQueryString(queryString);

            // Define the range query for the `@timestamp` field
            RangeQueryBuilder timestampRange = QueryBuilders.rangeQuery("@timestamp")
                    .from(startTime)
                    .to(endTime);

            // Combine the dynamic query with the timestamp range query
            BoolQueryBuilder finalQuery = QueryBuilders.boolQuery()
                    .must(dynamicQuery)
                    .must(timestampRange);

            // Set the combined query
            searchSourceBuilder.query(finalQuery);

            System.out.println("Dynamic Query: " + finalQuery);

            // Add a terms aggregation to group by "normalized_message" and count duplicates
            searchSourceBuilder.aggregation(AggregationBuilders.terms("message_terms")
                    .field("normalized_message")
                    .minDocCount(1) // Minimum count of documents for a term to be included
                    .subAggregation(
                            AggregationBuilders.topHits("top_docs")
                                    .size(1) // Number of hits to retrieve per bucket
                                    .fetchSource(new String[]{"message"}, null)
                    )
            );

            // Set the search source (query) for the request
            searchRequest.source(searchSourceBuilder);

            // Execute the search request
            SearchResponse searchResponse = client.search(searchRequest, RequestOptions.DEFAULT);

            // Process only the aggregations
            processAggregations(searchResponse, fileName);

        } catch (IOException e) {
            System.err.println("Elasticsearch IO Error: " + e.getMessage());
            e.printStackTrace();
            throw e;
        } catch (Exception e) {
            System.err.println("Unexpected error during search: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
        // Note: Don't close the client here as it's used for multiple queries
    }

    private static void searchDocuments2(String index) throws IOException {

        try {

// Define the scroll context (for batch fetching)
            final Scroll scroll = new Scroll(TimeValue.timeValueMinutes(1));  // Set scroll timeout to 1 minute

            // Define the search request for your index
            SearchRequest searchRequest = new SearchRequest(index);  // Replace with your actual index
            SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();

            // Define the range query for the `@timestamp` field
            String startTime = "2025-01-01T00:00:00";
            String endTime = "2025-01-31T23:59:59";
            searchSourceBuilder.query(QueryBuilders.rangeQuery("@timestamp").from(startTime).to(endTime));

            // Increase the size to retrieve more documents in a single batch (e.g., 1000)
            searchSourceBuilder.size(10000);  // Adjust size as per your requirements

            // Specify that only the "message" field should be returned
            searchSourceBuilder.fetchSource(new String[]{"message"}, null);  // Only retrieve the "message" field

            // Add a terms aggregation to group by "message" and count duplicates
            searchSourceBuilder.aggregation(AggregationBuilders.terms("message_terms")
//                    .field("message.keyword")  // Use `.keyword` to ensure we group by exact message values
                            .field("normalized_message")  // Use `.keyword` to ensure we group by exact message values
                            .minDocCount(1)  // Minimum count of documents for a term to be included
                            .subAggregation(
                                    AggregationBuilders.topHits("top_docs")
                                            .size(1) // Number of hits to retrieve per bucket
                                            .fetchSource(new String[]{"message"}, null)
                            )
            );

            // Set the search source (query) for the request
            searchRequest.source(searchSourceBuilder);
            searchRequest.scroll(scroll);  // Apply the scroll context to the search request

            // Execute the search request
            SearchResponse searchResponse = client.search(searchRequest, RequestOptions.DEFAULT);

            // Retrieve the scroll ID from the initial response
            String scrollId = searchResponse.getScrollId();

            // Process the initial batch of search results and aggregations
            processHits(searchResponse);
            processAggregations(searchResponse, "unique_file_name1");

            // Continue scrolling to fetch additional batches, if available
            while (true) {
                // Create a search scroll request with the scroll ID
                SearchScrollRequest scrollRequest = new SearchScrollRequest(scrollId);
                scrollRequest.scroll(TimeValue.timeValueMinutes(1));  // Keep the scroll context alive for another minute

                // Execute the scroll request to fetch the next batch of results
                searchResponse = client.scroll(scrollRequest, RequestOptions.DEFAULT);

                // Process the results of the scroll batch
                processHits(searchResponse);
                processAggregations(searchResponse, "unique_file_name1");

                // Retrieve the new scroll ID
                scrollId = searchResponse.getScrollId();

                // Break out of the loop if no more hits are returned
                if (searchResponse.getHits().getHits().length == 0) {
                    break;
                }
            }

//            // Clear the scroll context
            ClearScrollRequest clearScrollRequest = new ClearScrollRequest();
            clearScrollRequest.addScrollId(searchResponse.getScrollId());
            client.clearScroll(clearScrollRequest, RequestOptions.DEFAULT);

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                client.close();  // Always close the client when done
            } catch (IOException e) {
                e.printStackTrace();
            }

        }
    }

    private static void processHits(SearchResponse searchResponse) {

        System.out.println("------Process Hits------");
        // Handle the search hits (documents) in the response
        if (searchResponse.getHits().getTotalHits().value > 0) {
            System.out.println("Found " + searchResponse.getHits().getTotalHits().value + " documents in this batch.");
            // Process each hit (document) in the response
            searchResponse.getHits().forEach(hit -> {
                // Extract the "message" field from the source
                String message = (String) hit.getSourceAsMap().get("message");
                if (message != null) {
                    System.out.println("Message: " + message);
                } else {
                    System.out.println("Message is null");
                }
            });
        } else {
            System.out.println("No documents found in this batch.");
        }
    }

    private static void processAggregations(SearchResponse searchResponse, String fileName) {

        System.out.println("------Process Aggregations------");
        // Process the aggregations for duplicate "message" values
        Aggregations aggregations = searchResponse.getAggregations();
        if (aggregations != null) {
            Terms messageTerms = aggregations.get("message_terms");
            if (messageTerms != null) {
                // Create file path for writing modified messages
                String filePath = "logs/" + fileName + ".txt";
                
                for (Terms.Bucket bucket : messageTerms.getBuckets()) {
                    String key = bucket.getKeyAsString();
                    long count = bucket.getDocCount();
                    System.out.println("------Duplicate Message------");
                    System.out.println("Key: " + key);
                    System.out.println("Count: " + count);

                    // Get the top hits for this bucket
                    TopHits topHits = bucket.getAggregations().get("top_docs");
                    for (SearchHit hit : topHits.getHits().getHits()) {
                        String message = (String) hit.getSourceAsMap().get("message");
                        System.out.println("Message: " + message);
                        // Alter the message field dynamically
                        String modifiedMessage = alterMessage(message);
                        System.out.println("Modified Message: " + modifiedMessage);
                        
                        // Write modified message to file
                        writeToFile(filePath, modifiedMessage);
                    }
                }
            } else {
                System.out.println("messageTerms is null.");
            }
        } else {
            System.out.println("No aggregations found in the search response.");
        }
    }

    // Method to modify the message field (e.g., replacing "logid" with "appleid")
    private static String alterMessage(String message) {
        // Replace "logid" with "appleid" dynamically
//        return message.replace("logid", "appleid");
        return message.replace("", "");
    }

    // Method to write modified messages to a file
    private static void writeToFile(String filePath, String content) {
        try {
            java.nio.file.Files.write(
                java.nio.file.Paths.get(filePath), 
                (content + System.lineSeparator()).getBytes(), 
                java.nio.file.StandardOpenOption.CREATE, 
                java.nio.file.StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Method to write cronjob execution logs to a dedicated log file
    private static void writeToLogFile(String logFileName, String logMessage) {
        try {
            String logFilePath = "logs/" + logFileName;
            java.nio.file.Files.write(
                java.nio.file.Paths.get(logFilePath), 
                (logMessage + System.lineSeparator()).getBytes(), 
                java.nio.file.StandardOpenOption.CREATE, 
                java.nio.file.StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            System.err.println("Error writing to log file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    //    @GetMapping("/v1/log_processing_aggregations_upper")
//    public ResponseEntity<Map<String, Object>> processLogProcessings() {
//        try {
//            var elasticSearchIndex = "logs-*";
//            // Date range for the search
//            String startTime = "2025-01-01T00:00:00";
//            String endTime = "2025-01-31T23:59:59";
//            //String uniqueFileName = "unique_file_name1";
//            ServiceResponseModal response = logProcessingUpperService.processLogProcessings(elasticSearchIndex, startTime, endTime);
//            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
//        } catch (Exception ex) {
//            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
//        }
//    }
    @PostMapping("/v1/log_processing_aggregations_upper")
    public ResponseEntity<Map<String, Object>> processLogProcessings(@RequestBody JTestQueryRequestModel request) {
        try {
            // Initialize the client
            initializeElasticsearchClient();
            
            // Create a unique filename for this request
            String fileName = "query_" + System.currentTimeMillis();
            
            // Use the new searchDocumentsWithQueryString method
            searchDocumentsWithQueryString(
                request.getElasticSearchIndex(), 
                request.getQueryString(), 
                request.getStartTime(), 
                request.getEndTime(),
                fileName
            );
            
            return JsonUtil.generateResponseEntity(true, "200", "Query executed successfully!", null);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    /**
     * Process log aggregations for the previous 10 minutes
     * Designed to be called by a cronjob every 10 minutes
     */
    @GetMapping("/v1/log_processing_aggregations_upper_new")
    public ResponseEntity<Map<String, Object>> processLogProcessingsUpper() {
        // Log the start of execution
        java.time.LocalDateTime executionStart = java.time.LocalDateTime.now();
        String logMessage = "=== CRONJOB EXECUTION STARTED === " + executionStart.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println(logMessage);
        writeToLogFile("cronjob_execution.log", logMessage);
        
        try {
            // Initialize the client
            initializeElasticsearchClient();
            
            // Get all sources
            ServiceResponseModal sourcesResponse = sourceService.getSources();
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
            
            JsonNode sourcesRoot = objectMapper.valueToTree(sourcesResponse.getContent());
            JsonNode sourcesArray = sourcesRoot.get("data");
            
            if (sourcesArray == null || !sourcesArray.isArray() || sourcesArray.size() == 0) {
                return JsonUtil.generateResponseEntity(false, "404", "No sources found", null);
            }
            
            // Get executions list
            JExecutionListRequestModel executionListRequest = new JExecutionListRequestModel();
            executionListRequest.offset = 0;
            executionListRequest.limit = 100; // Get all executions
            ServiceResponseModal executionsResponse = executionService.getExecutionList(executionListRequest);
            
            JsonNode executionsRoot = objectMapper.valueToTree(executionsResponse.getContent());
            JsonNode executionsArray = executionsRoot.get("data");
            
            if (executionsArray == null || !executionsArray.isArray() || executionsArray.size() == 0) {
                return JsonUtil.generateResponseEntity(false, "404", "No executions found", null);
            }
            
            // Calculate previous 10 minutes
            java.time.LocalDateTime now = java.time.LocalDateTime.now();
            java.time.LocalDateTime tenMinutesAgo = now.minusMinutes(10);
            
            // Format dates properly for Elasticsearch @timestamp field
            // String startTime = tenMinutesAgo.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
            // String endTime = now.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
            
            // For testing with specific date range (uncomment if needed)
            // String startTime = "2024-09-04T00:00:00";
            // String endTime = "2024-09-04T23:59:59";
            
            // For testing with a broader range to see if data exists
            String startTime = "2024-01-01T00:00:00";
            String endTime = "2025-12-31T23:59:59";
            
            System.out.println("Processing for TESTING with broad date range");
            System.out.println("Time range: " + startTime + " to " + endTime);
            
            // Log processing details
            String processingDetails = "Processing " + sourcesArray.size() + " sources and " + executionsArray.size() + " executions";
            System.out.println(processingDetails);
            writeToLogFile("cronjob_execution.log", processingDetails);
            
            // Process each source
            for (JsonNode source : sourcesArray) {
                String elasticSearchIndex = source.get("elasticSearchIndex").asText();
                String sourceName = source.get("name").asText();
                
                System.out.println("Processing source: " + sourceName + " with index: " + elasticSearchIndex);
                
                // Process each execution for this source
                for (JsonNode execution : executionsArray) {
                    String executionName = execution.get("name").asText();
                    String queryString = execution.get("queryString").asText();
                    
                    if (queryString != null && !queryString.trim().isEmpty()) {
                        System.out.println("Processing execution: " + executionName + " with query: " + queryString);
                        
                        try {
                            System.out.println("=== Starting query execution ===");
                            System.out.println("Index: " + elasticSearchIndex);
                            System.out.println("Query: " + queryString);
                            System.out.println("Time range: " + startTime + " to " + endTime);
                            
                            // Create a unique filename for this source and execution
                            String currentTime = now.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
                            String fileName = sourceName + "_" + executionName + "_" + currentTime;
                            
                            // Execute the query for this source and execution
                            searchDocumentsWithQueryString(elasticSearchIndex, queryString, startTime, endTime, fileName);
                            
                            System.out.println("=== Query execution completed successfully ===");
                        } catch (Exception e) {
                            System.err.println("=== ERROR DETAILS ===");
                            System.err.println("Error processing execution " + executionName + " for source " + sourceName);
                            System.err.println("Error message: " + e.getMessage());
                            System.err.println("Error type: " + e.getClass().getSimpleName());
                            e.printStackTrace();
                            System.err.println("=== END ERROR DETAILS ===");
                        }
                    } else {
                        // System.out.println("Skipping execution " + executionName + " - no query string available");
                    }
                }
            }
            
            // Close the Elasticsearch client after all processing is done
            try {
                if (client != null) {
                    client.close();
                    System.out.println("Elasticsearch client closed successfully");
                }
            } catch (IOException e) {
                System.err.println("Error closing Elasticsearch client: " + e.getMessage());
            }
            
            // Log successful completion
            java.time.LocalDateTime executionEnd = java.time.LocalDateTime.now();
            String successMessage = "=== CRONJOB EXECUTION COMPLETED SUCCESSFULLY === " + executionEnd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            System.out.println(successMessage);
            writeToLogFile("cronjob_execution.log", successMessage);
            
            return JsonUtil.generateResponseEntity(true, "200", "All sources and executions processed successfully!", null);
        } catch (Exception ex) {
            // Log error
            java.time.LocalDateTime errorTime = java.time.LocalDateTime.now();
            String errorMessage = "=== CRONJOB EXECUTION FAILED === " + errorTime.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + " - Error: " + ex.getMessage();
            System.err.println(errorMessage);
            writeToLogFile("cronjob_execution.log", errorMessage);
            
            // Close the client even if there's an error
            try {
                if (client != null) {
                    client.close();
                }
            } catch (IOException e) {
                System.err.println("Error closing Elasticsearch client: " + e.getMessage());
            }
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
}