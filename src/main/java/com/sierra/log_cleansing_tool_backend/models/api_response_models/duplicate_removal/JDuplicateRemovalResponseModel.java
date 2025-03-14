package com.sierra.log_cleansing_tool_backend.models.api_response_models.duplicate_removal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JDuplicateRemovalResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("countSendIndex")
    public String countSendIndex;

    @JsonProperty("countSendRequired")
    public String countSendRequired;

}