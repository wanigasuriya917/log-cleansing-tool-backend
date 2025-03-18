package com.sierra.log_cleansing_tool_backend.models.api_response_models.execution;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JExecutionResponseModel {
    @JsonProperty("id")
    public long id;

    @JsonProperty("name")
    public String name;

//    @JsonProperty("is_active")
//    public long is_active;
}
