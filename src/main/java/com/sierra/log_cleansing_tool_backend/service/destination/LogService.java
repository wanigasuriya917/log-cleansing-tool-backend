package com.sierra.log_cleansing_tool_backend.service.destination;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

@Service
public class LogService implements ILogService {

    @Value("${log.file.path}")
    private String logFilePath;

    @PostConstruct
    public void init(){
        System.out.println("logs file path - "+ logFilePath);
    }

    @Override
    public void writeToLogFile(String fileName, String[] messages) {
        try {
            System.out.println("------Process Messages------");

            if (messages != null && messages.length > 0) {

                System.out.println("Message: " + Arrays.toString(messages));

                // Ensure the "logs" directory exists
                String fullFilePath = logFilePath + File.separator + fileName + ".txt";
                System.out.println(logFilePath);
                File logDir = new File(logFilePath);

                if (!logDir.exists()) {
                    logDir.mkdirs();  // Creates the directory if it doesn't exist
                }

                //add a space after a message for print next message with new line
                String content = String.join(System.lineSeparator(), messages);

                // write the message to the log file
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(fullFilePath, true))) {
//                    String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
//                    writer.write(timestamp + " - " + message);
                    writer.write(content);
                }
            } else {
                System.out.println("------No messages to process------");
            }

        } catch (IOException e) {
            System.err.println("Failed to write to log file: " + e.getMessage());
        }
    }
}
