package com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic_symbol;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JProcessingLogicSymbolResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("name")
    public String name;

    @JsonProperty("code")
    public String code;

    @JsonProperty("symbol")
    public String symbol;

}
