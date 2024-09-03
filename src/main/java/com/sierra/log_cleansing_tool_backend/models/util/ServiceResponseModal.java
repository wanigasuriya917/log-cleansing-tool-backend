package com.sierra.log_cleansing_tool_backend.models.util;

import lombok.Data;

@Data
public class ServiceResponseModal<T> {

    public boolean status;
    public T content;
    public String errorCode;
    public String message;

    public ServiceResponseModal(boolean status, T content, String errorCode, String message) {
        this.status = status;
        this.content = content;
        this.errorCode = errorCode;
        this.message = message;
    }
}
