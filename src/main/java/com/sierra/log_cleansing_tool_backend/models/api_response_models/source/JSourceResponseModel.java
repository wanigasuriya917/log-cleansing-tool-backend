package com.sierra.log_cleansing_tool_backend.models.api_response_models.source;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.filter_type.JFilterTypeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.user.JUserItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.user.JUserRegisterResponseModel;

import java.util.Date;

public class JSourceResponseModel {
    @JsonProperty("id")
    public String id;

    @JsonProperty("name")
    public String name;

    @JsonProperty("uniqueIdentifier")
    public String uniqueIdentifier;

    @JsonProperty("isActive")
    public String isActive;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("createdAt")
    public Date createdAt;

    @JsonProperty("createdBy")
    public JUserItemResponseModel createdBy;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("updatedAt")
    public Date updatedAt;

    @JsonProperty("updatedBy")
    public JUserItemResponseModel updatedBy;

    @JsonProperty("logDelimiter")
    public String logDelimiter;

    @JsonProperty("stringDelimiter")
    public String stringDelimiter;

    @JsonProperty("elasticSearchIndex")
    public String elasticSearchIndex;

}
