package com.sierra.log_cleansing_tool_backend.service.destination;

public interface ILogService {
    void writeToLogFile(String fileName, String[] messages);
}
