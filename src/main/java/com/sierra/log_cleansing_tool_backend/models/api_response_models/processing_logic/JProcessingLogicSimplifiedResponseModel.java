package com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic_symbol.JProcessingLogicSymbolResponseModel;

public class JProcessingLogicSimplifiedResponseModel {

    @JsonProperty("logFilter")
    public JLogFilterResponseModel logFilter;

    @JsonProperty("processingLogicSymbol")
    public JProcessingLogicSymbolResponseModel processingLogicSymbol;

}
