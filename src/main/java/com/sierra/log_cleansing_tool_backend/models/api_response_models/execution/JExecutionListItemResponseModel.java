package com.sierra.log_cleansing_tool_backend.models.api_response_models.execution;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public class JExecutionListItemResponseModel {

    @JsonProperty("id")
    public int id;

    @JsonProperty("name")
    public String name;

    @JsonProperty("description")
    public String description;

    @JsonProperty("status")
    public String status;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("createdAt")
    public Date createdAt;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("updatedAt")
    public Date updatedAt;

}

