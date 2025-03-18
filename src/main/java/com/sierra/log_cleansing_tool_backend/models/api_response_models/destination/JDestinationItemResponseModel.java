package com.sierra.log_cleansing_tool_backend.models.api_response_models.destination;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.duplicate_removal.JDuplicateRemovalResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution_logic.JExecutionLogicItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution_logic.JExecutionLogicResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.source.JSourceResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.user.JUserItemResponseModel;

import java.util.Date;

public class JDestinationItemResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("name")
    public String name;

    @JsonProperty("execution")
    public JExecutionResponseModel execution;

    @JsonProperty("source")
    public JSourceResponseModel source;

    @JsonProperty("duplicateRemoval")
    public JDuplicateRemovalResponseModel duplicateRemoval;

    @JsonProperty("uniqueFileName")
    public String uniqueFileName;

    @JsonProperty("isActive")
    public String isActive;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("createdAt")
    public Date createdAt;

    @JsonProperty("createdBy")
    public JUserItemResponseModel createdBy;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("updatedAt")
    public Date updatedAt;

    @JsonProperty("updatedBy")
    public JUserItemResponseModel updatedBy;

}
