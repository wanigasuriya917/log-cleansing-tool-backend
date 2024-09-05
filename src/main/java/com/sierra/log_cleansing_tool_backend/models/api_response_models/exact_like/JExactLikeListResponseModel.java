package com.sierra.log_cleansing_tool_backend.models.api_response_models.exact_like;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JExactLikeListResponseModel {
    @JsonProperty("data")
    public List<JExactLikeResponseModel> data;
}
