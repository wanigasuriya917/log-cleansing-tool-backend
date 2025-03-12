package com.sierra.log_cleansing_tool_backend.models.api_response_models.source;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JSourceListResponseModel {
    @JsonProperty("data")
    public List<JSourceResponseModel> data;
}
