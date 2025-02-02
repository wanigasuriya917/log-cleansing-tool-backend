package com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Valid
public class JProcessingLogicExecutionRequestModel {

    @NotNull
    @JsonProperty("executionId")
    public int executionId;

}
