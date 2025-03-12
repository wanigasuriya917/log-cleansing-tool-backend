package com.sierra.log_cleansing_tool_backend.models.api_request_models.source;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Valid
public class JSourceCreateRequestModel {
    @NotNull
    @JsonProperty("name")
    public String name;

    @NotNull
    @JsonProperty("unique_identifier")
    public String uniqueIdentifier;

    @NotNull
    @JsonProperty("log_delimiter")
    public String logDelimiter;

    @JsonProperty("string_delimiter")
    public String stringDelimiter;

    @JsonProperty("elastic_search_index")
    public String elasticSearchIndex;

}
