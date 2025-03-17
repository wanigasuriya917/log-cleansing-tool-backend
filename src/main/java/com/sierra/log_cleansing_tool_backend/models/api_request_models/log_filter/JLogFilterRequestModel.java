package com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Valid
public class JLogFilterRequestModel {
    @NotNull
    @JsonProperty("id")
    public int id;

    @NotNull
    @JsonProperty("logString")
    public String logString;

}
