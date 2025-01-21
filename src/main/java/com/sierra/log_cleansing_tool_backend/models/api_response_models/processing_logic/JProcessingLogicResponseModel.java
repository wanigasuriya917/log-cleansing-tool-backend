package com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.duplicate_removal.JDuplicateRemovalResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic_symbol.JProcessingLogicSymbolResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_type.JProcessingTypeResponseModel;

import java.util.Date;

public class JProcessingLogicResponseModel {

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

    @JsonProperty("isActive")
    public int isActive;

//    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
//    @JsonProperty("createdAt")
//    public Date createdAt;
//
//    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
//    @JsonProperty("updatedAt")
//    public Date updatedAt;

}
