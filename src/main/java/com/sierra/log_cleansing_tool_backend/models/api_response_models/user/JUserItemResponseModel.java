package com.sierra.log_cleansing_tool_backend.models.api_response_models.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public class JUserItemResponseModel {

    @JsonProperty("email")
    public String email;

}
