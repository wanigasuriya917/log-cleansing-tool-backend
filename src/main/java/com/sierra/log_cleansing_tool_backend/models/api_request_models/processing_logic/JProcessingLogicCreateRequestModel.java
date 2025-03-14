package com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Valid
public class JProcessingLogicCreateRequestModel {

    @NotNull
    @JsonProperty("executionLogicName")
    public String executionLogicName;

    @NotNull
    @JsonProperty("executionName")
    public String executionName;

    @NotNull
    @JsonProperty("logFilterLogString")
    public String logFilterLogString;

    @NotNull
    @JsonProperty("processingLogicSymbolCode")
    public String processingLogicSymbolCode;

    @NotNull
    @JsonProperty("processingTypeCode")
    public String processingTypeCode;

    @NotNull
    @JsonProperty("orderNumber")
    public int orderNumber;

//    @JsonProperty("isActive")
//    public int isActive;

}