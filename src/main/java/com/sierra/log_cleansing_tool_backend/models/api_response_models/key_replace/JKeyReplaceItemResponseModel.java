package com.sierra.log_cleansing_tool_backend.models.api_response_models.key_replace;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.destination.JDestinationItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.destination.JDestinationResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.exact_like.JExactLikeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.filter_type.JFilterTypeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.include_exclude.JIncludeExcludeResponseModel;

public class JKeyReplaceItemResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("destination")
    public JDestinationResponseModel destination;

    @JsonProperty("keyName")
    public String keyName;

    @JsonProperty("keyReplaceBy")
    public String keyReplaceBy;

}
