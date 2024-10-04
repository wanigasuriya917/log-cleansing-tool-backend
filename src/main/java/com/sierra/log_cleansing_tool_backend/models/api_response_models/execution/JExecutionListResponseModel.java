package com.sierra.log_cleansing_tool_backend.models.api_response_models.execution;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JExecutionListResponseModel {
    @JsonProperty("data")
    public List<JExecutionResponseModel> data;
}