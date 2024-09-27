package com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.exact_like.JExactLikeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.filter_type.JFilterTypeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.include_exclude.JIncludeExcludeResponseModel;

public class JLogFilterItemResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("logKey")
    public String logKey;

    @JsonProperty("logValue")
    public String logValue;

    @JsonProperty("filterType")
    public JFilterTypeResponseModel filterType;

    @JsonProperty("exactLike")
    public JExactLikeResponseModel exactLike;

    @JsonProperty("includeExclude")
    public JIncludeExcludeResponseModel includeExclude;

}
