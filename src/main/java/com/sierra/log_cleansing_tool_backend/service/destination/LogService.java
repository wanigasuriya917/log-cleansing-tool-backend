package com.sierra.log_cleansing_tool_backend.service.destination;
import org.elasticsearch.action.search.SearchResponse;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogService {

    private static final String LOG_FILE_PATH = "logs.txt";

    /**
     * Writes a message to the log file with a timestamp.
     * @param message The message to write to the log.
     */
    public static void writeToLogFile(String message) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE_PATH, true))) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            writer.write(timestamp + " - " + message);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Failed to write to log file: " + e.getMessage());
        }
    }

    public static void processHits(SearchResponse searchResponse) {
        // Handle the search hits (documents) in the response
        if (searchResponse.getHits().getTotalHits().value > 0) {
            System.out.println("Found " + searchResponse.getHits().getTotalHits().value + " documents in this batch.");

            // Write the total hits count to the log file
            writeToLogFile("Found " + searchResponse.getHits().getTotalHits().value + " documents in this batch.");

            // Process each hit (document) in the response
            searchResponse.getHits().forEach(hit -> {
                // Extract the "message" field from the source
                String message = (String) hit.getSourceAsMap().get("message");
                if (message != null) {
                    System.out.println("Message: " + message);

                    // Write the message to the log file
                    writeToLogFile("Message: " + message);
                }
            });
        } else {
            System.out.println("No documents found in this batch.");
            writeToLogFile("No documents found in this batch.");
        }
    }
}
