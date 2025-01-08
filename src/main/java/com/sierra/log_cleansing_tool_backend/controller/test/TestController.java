package com.sierra.log_cleansing_tool_backend.controller.test;

import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContexts;
import org.elasticsearch.action.search.ClearScrollRequest;
import org.elasticsearch.action.search.SearchScrollRequest;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.core.TimeValue;
import org.elasticsearch.search.Scroll;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.fetch.subphase.FetchSourceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.elasticsearch.action.get.GetRequest;
import org.elasticsearch.action.get.GetResponse;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.RestClientBuilder;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RequestOptions.Builder;
import org.elasticsearch.client.Request;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.builder.SearchSourceBuilder;

import javax.net.ssl.SSLContext;
import java.io.IOException;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    private static RestHighLevelClient client;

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
            RestClientBuilder builder = RestClient.builder(new HttpHost("152.42.222.247", 9200, "https"));
            builder.setHttpClientConfigCallback(httpClientBuilder -> httpClientBuilder.setDefaultCredentialsProvider(credentialsProvider));

            builder.setRequestConfigCallback(requestConfigBuilder ->
                    requestConfigBuilder.setConnectTimeout(5000).setSocketTimeout(60000));

            client = new RestHighLevelClient(builder);
//            searchDocuments("filebeat-*");
            searchDocuments("logs-aa1.log*");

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
//            SearchRequest searchRequest = new SearchRequest(index);
//            SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();
//            searchSourceBuilder.query(QueryBuilders.matchAllQuery());
//            searchRequest.source(searchSourceBuilder);
//
//            // Set up the timestamp range query
//            String startTime = "2024-09-01T00:00:00"; // Replace with your start time
//            String endTime = "2024-09-30T23:59:59"; // Replace with your end time
//            searchSourceBuilder.query(QueryBuilders.rangeQuery("@timestamp").from(startTime).to(endTime));
//
//            // Include only the 'message' field
//            String[] includeFields = new String[] {"message"};
//            FetchSourceContext fetchSourceContext = new FetchSourceContext(true, includeFields, null);
//            searchSourceBuilder.fetchSource(fetchSourceContext);
//
//            // Set size to a high number to fetch all documents, but beware of memory limits
//            searchSourceBuilder.size(10000); // Adjust this based on your data and memory limits
//
//            searchRequest.source(searchSourceBuilder);
//
//            // Execute the search request
//            SearchResponse searchResponse = client.search(searchRequest, RequestOptions.DEFAULT);
//
//            // Process the search response
//            Arrays.stream(searchResponse.getHits().getHits())
//                    .forEach(hit -> System.out.println(hit.getSourceAsMap().get("message")));


            // Define the scroll context
            final Scroll scroll = new Scroll(TimeValue.timeValueMinutes(1));

            // Create a search request with scroll
            SearchRequest searchRequest = new SearchRequest(index);
            SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();

            // Define the timestamp range query
            String startTime = "2024-10-01T00:00:00";
            String endTime = "2024-10-30T23:59:59";
            searchSourceBuilder.query(QueryBuilders.rangeQuery("@timestamp").from(startTime).to(endTime));

            // Include only the 'message' field
            String[] includeFields = new String[] {"message"};
            FetchSourceContext fetchSourceContext = new FetchSourceContext(true, includeFields, null);
            searchSourceBuilder.fetchSource(fetchSourceContext);

            searchSourceBuilder.size(5); // Set batch size
            searchRequest.source(searchSourceBuilder);
            searchRequest.scroll(scroll);

            // Execute the initial search
            SearchResponse searchResponse = client.search(searchRequest, RequestOptions.DEFAULT);

            // Process the search results
//            while (true) {
                for (SearchHit hit : searchResponse.getHits().getHits()) {

                    String log = hit.getSourceAsMap().get("message").toString();
                    System.out.println(log);
                    String delimiter = " "; // The symbol to break by
                    // Split the string using the delimiter
                    String[] parts = log.split(delimiter);
                    // Print the result
                    for (String part : parts) {
                        System.out.println("==========part===========");
                        System.out.println(part);
                        String keyValueDelimiter = "="; // The symbol to break the key value pair
                        // Split the string using the keyValueDelimiter
                        String[] keyValuePair = part.split(keyValueDelimiter);
                        if(keyValuePair.length == 2){
                            // Print the result
                            System.out.println("===key===:"+ keyValuePair[0]);
                            System.out.println("===value=:"+ keyValuePair[1]);
                        }

                    }
                    break;
                }

                // Get the scroll ID from the response
                String scrollId = searchResponse.getScrollId();

                // Create a new scroll request using the scroll ID
                SearchScrollRequest scrollRequest = new SearchScrollRequest(scrollId);
                scrollRequest.scroll(scroll);

                // Execute the scroll request
                searchResponse = client.scroll(scrollRequest, RequestOptions.DEFAULT);

                // If there are no more hits, break the loop
                if (searchResponse.getHits().getHits().length == 0) {
//                    break;
                }
//            }

            // Clear the scroll context
            ClearScrollRequest clearScrollRequest = new ClearScrollRequest();
            clearScrollRequest.addScrollId(searchResponse.getScrollId());
            client.clearScroll(clearScrollRequest, RequestOptions.DEFAULT);


        } catch (IOException e) {
            System.err.println("IOException during search request: --start");
            System.err.println(e.getMessage());
            System.err.println("IOException during search request:--end");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Unexpected during search request: --start");
            System.err.println(e.getMessage());
            System.err.println("Unexpected during search request:--end");
            e.printStackTrace();
        }
    }
}
