package com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JProcessingLogicListResponseModel {

    @JsonProperty("data")
    public List<JProcessingLogicItemResponseModel> data;

}
