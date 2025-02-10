package com.sierra.log_cleansing_tool_backend.models.api_request_models.key_replace;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Valid
public class JKeyReplaceCreateRequestModel {

    @NotNull
    @JsonProperty("destinationName")
    public String destinationName;

    @NotNull
    @JsonProperty("keyName")
    public String keyName;

    @NotNull
    @JsonProperty("keyReplaceBy")
    public String keyReplaceBy;

}
