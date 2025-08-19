package com.sierra.log_cleansing_tool_backend.models.api_response_models.execution;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic.JProcessingLogicSimplifiedResponseModel;

import java.util.List;

public class JExecutionWithProcessingLogicsResponseModel {

    @JsonProperty("id")
    public int id;

    @JsonProperty("name")
    public String name;

    @JsonProperty("processingLogics")
    public List<JProcessingLogicSimplifiedResponseModel> processingLogics;

    @JsonProperty("queryString")
    public String queryString;

}
