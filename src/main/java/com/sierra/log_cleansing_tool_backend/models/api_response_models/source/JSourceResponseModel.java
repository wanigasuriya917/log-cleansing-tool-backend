package com.sierra.log_cleansing_tool_backend.models.api_response_models.source;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JSourceResponseModel {
    @JsonProperty("id")
    public String id;

    @JsonProperty("name")
    public String name;

    @JsonProperty("unique_identifier")
    public String uniqueIdentifier;

    @JsonProperty("is_active")
    public String isActive;

    @JsonProperty("created_at")
    public String createdAt;

    @JsonProperty("created_by")
    public String createdBy;

    @JsonProperty("updated_at")
    public String updatedAt;

    @JsonProperty("updated_by")
    public String updatedBy;

    @JsonProperty("log_delimiter")
    public String logDelimiter;

    @JsonProperty("string_delimiter")
    public String stringDelimiter;

    @JsonProperty("elastic_search_index")
    public String elasticSearchIndex;

}
