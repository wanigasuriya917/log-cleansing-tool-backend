package com.sierra.log_cleansing_tool_backend.models.api_response_models.execution_logic;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JExecutionLogicListResponseModel {

    @JsonProperty("data")
    public List<JExecutionLogicResponseModel> data;

}
