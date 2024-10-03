package com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Valid
public class JProcessingLogicCreateRequestModel {

    @NotNull
    @JsonProperty("executionIsActive")
    public String executionIsActive;

    @NotNull
    @JsonProperty("processingTypeCode")
    public String processingTypeCode;

    @NotNull
    @JsonProperty("processingLogicSymbolCode")
    public String processingLogicSymbolCode;

    @JsonProperty("duplicateRemovalCountKey")
    public String duplicateRemovalCountKey;

    @JsonProperty("logFilterIsActive")
    public String logFilterIsActive;

}