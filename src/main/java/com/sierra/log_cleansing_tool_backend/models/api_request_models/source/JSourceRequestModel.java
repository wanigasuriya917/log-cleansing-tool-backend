package com.sierra.log_cleansing_tool_backend.models.api_request_models.source;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Valid
public class JSourceRequestModel {
    @NotNull
    @JsonProperty("id")
    public int id;
}
