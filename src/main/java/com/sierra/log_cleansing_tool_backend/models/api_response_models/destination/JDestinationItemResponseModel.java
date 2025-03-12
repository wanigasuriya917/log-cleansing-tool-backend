package com.sierra.log_cleansing_tool_backend.models.api_response_models.destination;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.duplicate_removal.JDuplicateRemovalResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution_logic.JExecutionLogicResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.source.JSourceResponseModel;

public class JDestinationItemResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("name")
    public String name;

    @JsonProperty("executionLogic")
    public JExecutionLogicResponseModel executionLogic;

    @JsonProperty("source")
    public JSourceResponseModel source;

    @JsonProperty("duplicateRemoval")
    public JDuplicateRemovalResponseModel duplicateRemoval;

    @JsonProperty("uniqueFileName")
    public String uniqueFileName;

    @JsonProperty("isActive")
    public String isActive;

//    @JsonProperty("createdAt")
//    public String createdAt;
//
//    @JsonProperty("createdBy")
//    public String createdBy;
//
//    @JsonProperty("updatedAt")
//    public String updatedAt;
//
//    @JsonProperty("updatedBy")
//    public String updatedBy;

}
