package com.sierra.log_cleansing_tool_backend.models.api_response_models.include_exclude;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JIncludeExcludeResponseModel {
    @JsonProperty("id")
    public long id;

    @JsonProperty("name")
    public String name;

    @JsonProperty("code")
    public String code;
}
