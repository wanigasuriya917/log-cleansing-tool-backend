package com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JLogFilterListResponseModel {

    @JsonProperty("data")
    public List<JLogFilterItemResponseModel> data;

}
