package com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_type;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;

public class JProcessingTypeRequestModel {
    @NotNull
    @JsonProperty("id")
    public int id;

    @NotNull
    @JsonProperty("code")
    public String code;
}
