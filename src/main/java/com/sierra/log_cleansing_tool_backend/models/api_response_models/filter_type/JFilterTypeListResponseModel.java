package com.sierra.log_cleansing_tool_backend.models.api_response_models.filter_type;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JFilterTypeListResponseModel {

    @JsonProperty("data")
    public List<JFilterTypeResponseModel> data;

}
