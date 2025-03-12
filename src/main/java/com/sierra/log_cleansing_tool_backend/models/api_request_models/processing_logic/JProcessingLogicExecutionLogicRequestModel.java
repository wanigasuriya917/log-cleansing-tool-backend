package com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;

public class JProcessingLogicExecutionLogicRequestModel {
    @NotNull
    @JsonProperty("executionLogicId")
    public int executionLogicId;

}
