package com.sierra.log_cleansing_tool_backend.models.api_response_models.include_exclude;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JIncludeExcludeListResponseModel {
    @JsonProperty("data")
    public List<JIncludeExcludeResponseModel> data;
}