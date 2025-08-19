package com.sierra.log_cleansing_tool_backend.service.execution;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.execution.JExecutionCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.execution.JExecutionListRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.destination.JDestinationResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionListItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionWithProcessingLogicsResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionWithProcessingLogicsListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic.JProcessingLogicSimplifiedResponseModel;
import com.sierra.log_cleansing_tool_backend.service.processing_logic.ProcessingLogicService;
import com.sierra.log_cleansing_tool_backend.models.db_models.*;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.ExecutionRepository;
import com.sierra.log_cleansing_tool_backend.repository.ProcessingLogicRepository;
import com.sierra.log_cleansing_tool_backend.service.user.UserService;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
    @Autowired
    private ProcessingLogicRepository processingLogicRepository;
    @Autowired
    private ProcessingLogicService processingLogicService;

    public ServiceResponseModal getExecutions() {
        List<Execution> executions = executionRepository.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JExecutionListItemResponseModel> executionListItemResponseModels = executions.stream()
                .map(a -> objectMapper.convertValue(a, JExecutionListItemResponseModel.class))
                .collect(Collectors.toList());

        JExecutionListResponseModel executionListResponseModel = new JExecutionListResponseModel();
        executionListResponseModel.data = executionListItemResponseModels;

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

    /**
     * Get executions with pagination
     * @param executionListRequestModel
     * @return
     */
    public ServiceResponseModal getExecutionList(JExecutionListRequestModel executionListRequestModel) {

        try {
            Pageable pageable = PageRequest.of(executionListRequestModel.offset, executionListRequestModel.limit);

            long totalRecords = executionRepository.count();
            List<Execution> executions = executionRepository.findAll(pageable).getContent();

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            
            List<JExecutionWithProcessingLogicsResponseModel> executionListResponseModels = executions.stream()
                    .map(execution -> {
                        JExecutionWithProcessingLogicsResponseModel executionModel = objectMapper.convertValue(execution, JExecutionWithProcessingLogicsResponseModel.class);
                        
                        // Get processing logics for this execution ordered by order_number
                        Sort sort = Sort.by(Sort.Direction.ASC, "orderNumber");
                        List<ProcessingLogic> processingLogics = processingLogicRepository.findByExecutionIdAndIsActive(execution.getId(), 1, sort);
                        
                        System.out.println("Execution ID: " + execution.getId() + ", Processing Logics found: " + processingLogics.size());
                        
                        List<JProcessingLogicSimplifiedResponseModel> processingLogicModels = processingLogics.stream()
                                .map(pl -> objectMapper.convertValue(pl, JProcessingLogicSimplifiedResponseModel.class))
                                .collect(Collectors.toList());
                        
                        executionModel.processingLogics = processingLogicModels;
                        
                        // Build query string from processing logics
                        String queryString = processingLogicService.buildQueryStringFromProcessingLogics(processingLogics);
                        executionModel.queryString = queryString;
                        
                        System.out.println("Execution ID: " + execution.getId() + ", Query String: " + queryString);
                        return executionModel;
                    })
                    .collect(Collectors.toList());

            JExecutionWithProcessingLogicsListResponseModel executionListResponseModel = new JExecutionWithProcessingLogicsListResponseModel();
            executionListResponseModel.data = executionListResponseModels;
            executionListResponseModel.totalRecords = totalRecords;
            executionListResponseModel.pageable = pageable;

            return new ServiceResponseModal(true, executionListResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }
}
