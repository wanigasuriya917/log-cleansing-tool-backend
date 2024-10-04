package com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic_symbol;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JProcessingLogicSymbolListResponseModel {
    @JsonProperty("data")
    public List<JProcessingLogicSymbolResponseModel> data;
}
