package com.sierra.log_cleansing_tool_backend.models.api_response_models.duplicate_removal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JDuplicateRemovalResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("countSendKey")
    public String countSendKey;

    @JsonProperty("countSendRequired")
    public String countSendRequired;

}