package com.sierra.log_cleansing_tool_backend.models.api_response_models.key_replace;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.destination.JDestinationResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.exact_like.JExactLikeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.filter_type.JFilterTypeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.include_exclude.JIncludeExcludeResponseModel;

import java.util.Date;

public class JKeyReplaceResponseModel {
    @JsonProperty("id")
    public long id;

    @JsonProperty("keyName")
    public String keyName;

    @JsonProperty("keyReplaceBy")
    public String keyReplaceBy;

    @JsonProperty("destination")
    public JDestinationResponseModel destination;

    @JsonProperty("isActive")
    public int isActive;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("createdAt")
    public Date createdAt;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("updatedAt")
    public Date updatedAt;

}