package com.sierra.log_cleansing_tool_backend.service.user;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.user.JUserLoginRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.user.JUserRegisterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.user.JUserLoginResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.user.JUserRegisterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.*;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.UserRepository;
import com.sierra.log_cleansing_tool_backend.security.JwtTokenProvider;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class UserService implements IUserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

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
            user.setUuid(UUID.randomUUID().toString());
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

    public ServiceResponseModal loginUser(JUserLoginRequestModel jUserLoginRequestModel) {

        try {
            if (jUserLoginRequestModel.email == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_REGISTRATION_EMAIL_IS_REQUIRED.getCode()), ErrorCode.USER_REGISTRATION_EMAIL_IS_REQUIRED.getMessage());
            }
            if (jUserLoginRequestModel.password == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_REGISTRATION_PASSWORD_IS_REQUIRED.getCode()), ErrorCode.USER_REGISTRATION_PASSWORD_IS_REQUIRED.getMessage());
            }
            User existingUser = userRepository.findByEmail(jUserLoginRequestModel.email);
            if (existingUser != null && passwordEncoder.matches(jUserLoginRequestModel.password, existingUser.getPassword())) {
                Map<String, Object> additionalClaims = new HashMap<>();
                additionalClaims.put("role", "USER"); // Example of adding a role
                additionalClaims.put("email", existingUser.getEmail()); // Adding user email

                String token = jwtTokenProvider.generateToken(existingUser.getUuid(), additionalClaims);
                JUserLoginResponseModel userLoginResponseModel = new JUserLoginResponseModel();
                userLoginResponseModel.token = token;
                return new ServiceResponseModal(true, userLoginResponseModel, null, "");
            }
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_LOGIN_INVALID_EMAIL_OR_PASSWORD.getCode()), ErrorCode.USER_LOGIN_INVALID_EMAIL_OR_PASSWORD.getMessage());

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

    @Override
    public User getUserByUuid(String uuid) {
        return userRepository.findByUuid(uuid);
    }

    @Override
    public User getUserByPrincipal(Object principal) {
        UserDetails userDetails = (UserDetails)principal;
        return this.getUserByUuid(userDetails.getUsername());
    }

}
