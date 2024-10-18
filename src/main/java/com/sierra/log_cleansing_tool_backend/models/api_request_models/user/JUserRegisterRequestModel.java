package com.sierra.log_cleansing_tool_backend.models.api_request_models.user;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;

@Valid
public class JUserRegisterRequestModel {

    @NotNull
    @Email
    @JsonProperty("email")
    public String email;

    @NotNull
    @JsonProperty("password")
    public String password;

}
