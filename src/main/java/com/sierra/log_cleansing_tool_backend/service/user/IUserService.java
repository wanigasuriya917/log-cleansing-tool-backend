package com.sierra.log_cleansing_tool_backend.service.user;


import com.sierra.log_cleansing_tool_backend.models.api_request_models.user.JUserLoginRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.user.JUserRegisterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.User;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface IUserService
{
    ServiceResponseModal registerUser(JUserRegisterRequestModel userRegisterRequestModel);

    ServiceResponseModal loginUser(JUserLoginRequestModel jUserLoginRequestModel);

    User getUserByUuid(String uuid);

    User getUserByPrincipal(Object principal);
}
