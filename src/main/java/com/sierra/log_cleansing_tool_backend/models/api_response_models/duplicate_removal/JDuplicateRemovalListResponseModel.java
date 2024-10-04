package com.sierra.log_cleansing_tool_backend.models.api_response_models.duplicate_removal;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JDuplicateRemovalListResponseModel {
    @JsonProperty("data")
    public List<JDuplicateRemovalResponseModel> data;
}
