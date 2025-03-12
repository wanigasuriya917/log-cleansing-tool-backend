package com.sierra.log_cleansing_tool_backend.models.api_response_models.execution_logic;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.destination.JDestinationResponseModel;

public class JExecutionLogicItemResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("name")
    public String name;

    @JsonProperty("is_active")
    public String is_active;
}
