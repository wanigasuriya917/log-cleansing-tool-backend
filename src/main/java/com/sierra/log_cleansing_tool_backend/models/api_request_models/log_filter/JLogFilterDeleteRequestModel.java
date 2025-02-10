package com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;

public class JLogFilterDeleteRequestModel {
    @NotNull
    @JsonProperty("id")
    public int id;

    @JsonProperty("isActive")
    public String isActive;

}