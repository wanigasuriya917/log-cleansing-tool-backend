package com.sierra.log_cleansing_tool_backend.models.api_request_models.test;

public class JTestQueryRequestModel {
    private String elasticSearchIndex;
    private String queryString;
    private String startTime;
    private String endTime;

    // Default constructor
    public JTestQueryRequestModel() {
    }

    // Constructor with all fields
    public JTestQueryRequestModel(String elasticSearchIndex, String queryString, String startTime, String endTime) {
        this.elasticSearchIndex = elasticSearchIndex;
        this.queryString = queryString;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // Getters and Setters
    public String getElasticSearchIndex() {
        return elasticSearchIndex;
    }

    public void setElasticSearchIndex(String elasticSearchIndex) {
        this.elasticSearchIndex = elasticSearchIndex;
    }

    public String getQueryString() {
        return queryString;
    }

    public void setQueryString(String queryString) {
        this.queryString = queryString;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
}
