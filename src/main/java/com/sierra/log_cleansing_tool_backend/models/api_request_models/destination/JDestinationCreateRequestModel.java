package com.sierra.log_cleansing_tool_backend.models.api_request_models.destination;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Valid
public class JDestinationCreateRequestModel {

    @NotNull
    @JsonProperty("executionLogicName")
    public String executionLogicName;

    @NotNull
    @JsonProperty("sourceName")
    public String sourceName;

    @NotNull
    @JsonProperty("duplicateRemovalKeyName")
    public String duplicateRemovalKeyName;

    @JsonProperty("name")
    public String name;

    @JsonProperty("uniqueFileName")
    public String uniqueFileName;

    @JsonProperty("isActive")
    public String isActive;

    @JsonProperty("createdAt")
    public String createdAt;

    @JsonProperty("createdBy")
    public String createdBy;

    @JsonProperty("updatedAt")
    public String updatedAt;

    @JsonProperty("updatedBy")
    public String updatedBy;

}
