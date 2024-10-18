package com.sierra.log_cleansing_tool_backend.service.user;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.user.JUserRegisterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.user.JUserRegisterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.*;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.UserRepository;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class UserService implements IUserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Register a new user
     * @param userRegisterRequestModel
     * @return
     */
    public ServiceResponseModal registerUser(JUserRegisterRequestModel userRegisterRequestModel) {

        try {

            if (userRegisterRequestModel.email == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_REGISTRATION_EMAIL_IS_REQUIRED.getCode()), ErrorCode.USER_REGISTRATION_EMAIL_IS_REQUIRED.getMessage());
            }

            if (userRegisterRequestModel.password == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_REGISTRATION_PASSWORD_IS_REQUIRED.getCode()), ErrorCode.USER_REGISTRATION_PASSWORD_IS_REQUIRED.getMessage());
            }

            if (userRepository.findByEmail(userRegisterRequestModel.email) != null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_REGISTRATION_EMAIL_IS_ALREADY_EXIST.getCode()), ErrorCode.USER_REGISTRATION_EMAIL_IS_ALREADY_EXIST.getMessage());
            }

            User user = new User();
            user.setEmail(userRegisterRequestModel.email);
            user.setPassword(passwordEncoder.encode(userRegisterRequestModel.password));
            user.setIsActive(1);
            user.setCreatedAt(new Date());
            user.setUpdatedAt(new Date());
            userRepository.save(user);
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JUserRegisterResponseModel userRegisterResponseModel = objectMapper.convertValue(user, JUserRegisterResponseModel.class);

            return new ServiceResponseModal(true, userRegisterResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }
}
