package com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.duplicate_removal.JDuplicateRemovalResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic_symbol.JProcessingLogicSymbolResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_type.JProcessingTypeResponseModel;

public class JProcessingLogicItemResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("execution")
    public JExecutionResponseModel execution;

    @JsonProperty("processingLogicSymbol")
    public JProcessingLogicSymbolResponseModel processingLogicSymbol;

    @JsonProperty("processingType")
    public JProcessingTypeResponseModel processingType;

//    @JsonProperty("duplicateRemoval")
//    public JDuplicateRemovalResponseModel duplicateRemoval;

    @JsonProperty("logFilter")
    public JLogFilterResponseModel logFilter;

}
