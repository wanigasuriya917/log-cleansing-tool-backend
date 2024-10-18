package com.sierra.log_cleansing_tool_backend.service.user;


import com.sierra.log_cleansing_tool_backend.models.api_request_models.user.JUserRegisterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface IUserService
{
    ServiceResponseModal registerUser(JUserRegisterRequestModel userRegisterRequestModel);
}
