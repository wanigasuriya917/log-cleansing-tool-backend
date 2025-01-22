package com.sierra.log_cleansing_tool_backend.service.destination;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogService {

    private static final String LOG_FILE_PATH = "logs/logs.txt";

    /**
     * Writes a message to the log file with a timestamp.
     * @param message The message to write to the log.
     */
    public static void writeToLogFile(String message) {
        try {
            // Ensure the "logs" directory exists
            File logDir = new File("logs");
            if (!logDir.exists()) {
                logDir.mkdirs();  // Creates the directory if it doesn't exist
            }

            // Now write the message to the log file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE_PATH, true))) {
                String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                writer.write(timestamp + " - " + message);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Failed to write to log file: " + e.getMessage());
        }
    }

    public static void processHits(String message) {
        System.out.println("------Process Message------");

        System.out.println("Message: " + message);

        writeToLogFile("Message: " + message);
    }

}
