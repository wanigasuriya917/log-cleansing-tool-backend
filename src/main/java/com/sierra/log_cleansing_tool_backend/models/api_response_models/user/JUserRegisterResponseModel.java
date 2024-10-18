package com.sierra.log_cleansing_tool_backend.models.api_response_models.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public class JUserRegisterResponseModel {

    @JsonProperty("id")
    public long id;

    @JsonProperty("uuid")
    public String uuid;

    @JsonProperty("email")
    public String email;

    @JsonProperty("isActive")
    public int isActive;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("createdAt")
    public Date createdAt;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @JsonProperty("updatedAt")
    public Date updatedAt;

}
