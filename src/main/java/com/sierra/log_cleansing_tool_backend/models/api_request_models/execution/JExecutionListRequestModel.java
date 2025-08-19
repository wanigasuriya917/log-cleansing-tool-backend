package com.sierra.log_cleansing_tool_backend.models.api_request_models.execution;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;

public class JExecutionListRequestModel {

    @JsonProperty("offset")
    public int offset;

    @JsonProperty("limit")
    public int limit;

}
