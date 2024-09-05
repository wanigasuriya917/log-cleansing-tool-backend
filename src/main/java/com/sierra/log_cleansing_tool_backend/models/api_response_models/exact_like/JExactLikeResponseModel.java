package com.sierra.log_cleansing_tool_backend.models.api_response_models.exact_like;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JExactLikeResponseModel {
    @JsonProperty("id")
    public long id;

    @JsonProperty("name")
    public String name;

    @JsonProperty("code")
    public String code;
}
