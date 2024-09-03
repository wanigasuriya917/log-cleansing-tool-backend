package com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.filter_type.JFilterTypeResponseModel;

public class JLogFilterItemResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("logKey")
    public String logKey;

    @JsonProperty("logValue")
    public String logValue;

    @JsonProperty("filterType")
    public JFilterTypeResponseModel filterType;

}
