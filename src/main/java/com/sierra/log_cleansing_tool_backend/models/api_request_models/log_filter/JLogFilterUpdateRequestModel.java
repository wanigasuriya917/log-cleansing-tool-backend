package com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Valid
public class JLogFilterUpdateRequestModel {

    @NotNull
    @JsonProperty("id")
    public int id;

    @NotNull
    @JsonProperty("filterTypeCode")
    public String filterTypeCode;

    @NotNull
    @JsonProperty("exactLikeCode")
    public String exactLikeCode;

    @NotNull
    @JsonProperty("includeExcludeCode")
    public String includeExcludeCode;

    @JsonProperty("logKey")
    public String logKey;

    @JsonProperty("logValue")
    public String logValue;

}
