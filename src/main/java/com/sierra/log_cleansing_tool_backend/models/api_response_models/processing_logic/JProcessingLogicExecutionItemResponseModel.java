package com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic_symbol.JProcessingLogicSymbolResponseModel;

public class JProcessingLogicExecutionItemResponseModel {

    @JsonProperty("id")
    public long id;

//    @JsonProperty("executionLogic")
//    public JExecutionLogicResponseModel executionLogic;
//
//    @JsonProperty("execution")
//    public JExecutionResponseModel execution;

    @JsonProperty("logFilter")
    public JLogFilterResponseModel logFilter;

    @JsonProperty("processingLogicSymbol")
    public JProcessingLogicSymbolResponseModel processingLogicSymbol;

//    @JsonProperty("processingType")
//    public JProcessingTypeResponseModel processingType;
//
//    @JsonProperty("orderNumber")
//    public int orderNumber;
//
//    @JsonProperty("isActive")
//    public int isActive;

}
