package com.sierra.log_cleansing_tool_backend.models.api_request_models.execution;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;

public class JExecutionCreateRequestModel {
    @NotNull
    @JsonProperty("name")
    public String name;
}
