package com.sierra.log_cleansing_tool_backend.models.api_response_models.key_replace;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JKeyReplaceListResponseModel {

    @JsonProperty("data")
    public List<JKeyReplaceItemResponseModel> data;

}
