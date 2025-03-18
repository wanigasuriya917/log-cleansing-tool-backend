package com.sierra.log_cleansing_tool_backend.service.execution;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.execution.JExecutionCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.destination.JDestinationResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.*;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.ExecutionRepository;
import com.sierra.log_cleansing_tool_backend.service.user.UserService;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExecutionService<T> implements IExecutionService {

    @Autowired
    ExecutionRepository executionRepository;

    @Autowired
    Environment env;
    @Autowired
    private UserService userService;

    public ServiceResponseModal getExecutions() {
        List<Execution> executions = executionRepository.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JExecutionResponseModel> logFilterItemResponseModels = executions.stream()
                .map(a -> objectMapper.convertValue(a, JExecutionResponseModel.class))
                .collect(Collectors.toList());

        JExecutionListResponseModel executionListResponseModel = new JExecutionListResponseModel();
        executionListResponseModel.data = logFilterItemResponseModels;

        return new ServiceResponseModal(true, executionListResponseModel, null, "");
    }

    /**
     * Save the destination
     * parameters are validated
     * @param executionCreateRequestModel
     * @return
     */
    public ServiceResponseModal saveExecution(JExecutionCreateRequestModel executionCreateRequestModel) {

        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_NOT_AUTHENTICATED.getCode()), ErrorCode.USER_NOT_AUTHENTICATED.getMessage());
            }

            // Get the currentUser through principal object
            Object principal = authentication.getPrincipal();
            User currentUser = userService.getUserByPrincipal(principal);
            if (currentUser == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_NOT_FOUND.getCode()), ErrorCode.USER_NOT_FOUND.getMessage());
            }

            if (executionCreateRequestModel.name == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.EXECUTION_NAME_REQUIRED.getCode()), ErrorCode.EXECUTION_NAME_REQUIRED.getMessage());
            }

            Execution execution = new Execution();
            execution.setName(executionCreateRequestModel.name);
            execution.setIsActive(1);
            executionRepository.save(execution);
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JExecutionResponseModel executionResponseModel = objectMapper.convertValue(execution, JExecutionResponseModel.class);

            return new ServiceResponseModal(true, executionResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }
}
