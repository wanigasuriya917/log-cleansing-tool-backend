package com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_type;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.include_exclude.JIncludeExcludeResponseModel;

import java.util.List;

public class JProcessingTypeListResponseModel {

    @JsonProperty("data")
    public List<JProcessingTypeResponseModel> data;

}
