package com.sierra.log_cleansing_tool_backend.models.api_response_models.duplicate_removal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JDuplicateRemovalResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("is_count")
    public Float is_count;

    @JsonProperty("countKey")
    public String countKey;

}