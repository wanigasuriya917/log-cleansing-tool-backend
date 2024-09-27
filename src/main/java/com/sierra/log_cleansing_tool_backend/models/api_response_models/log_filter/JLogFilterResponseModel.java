package com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.exact_like.JExactLikeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.filter_type.JFilterTypeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.include_exclude.JIncludeExcludeResponseModel;

import java.util.Date;

public class JLogFilterResponseModel {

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

    @JsonProperty("isActive")
    public int isActive;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("createdAt")
    public Date createdAt;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("updatedAt")
    public Date updatedAt;

}
