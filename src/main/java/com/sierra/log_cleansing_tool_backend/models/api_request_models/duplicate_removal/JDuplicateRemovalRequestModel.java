package com.sierra.log_cleansing_tool_backend.models.api_request_models.duplicate_removal;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;

public class JDuplicateRemovalRequestModel {
    @NotNull
    @JsonProperty("id")
    public int id;

    @NotNull
    @JsonProperty("countSendIndex")
    public String countSendIndex;
}
