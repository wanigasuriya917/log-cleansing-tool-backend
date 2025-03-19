package com.sierra.log_cleansing_tool_backend.models.api_request_models.destination;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.annotation.Nullable;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Valid
public class JDestinationCreateRequestModel {

    @NotNull
    @JsonProperty("executionId")
    public Integer executionId;

    @NotNull
    @JsonProperty("sourceId")
    public Integer sourceId;

    @Nullable
    @JsonProperty("duplicateRemovalIndex")
    public String duplicateRemovalIndex;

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
