package com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public class JFilterTypeResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("name")
    public String name;

    @JsonProperty("code")
    public String code;

}
