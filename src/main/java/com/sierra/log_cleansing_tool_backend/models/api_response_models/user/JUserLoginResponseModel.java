package com.sierra.log_cleansing_tool_backend.models.api_response_models.user;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JUserLoginResponseModel {

    @JsonProperty("token")
    public String token;
}
