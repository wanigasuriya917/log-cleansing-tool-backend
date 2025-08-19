package com.sierra.log_cleansing_tool_backend.service.processing_logic;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicExecutionRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic.JProcessingLogicItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic.JProcessingLogicListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic.JProcessingLogicResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.*;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.*;
import com.sierra.log_cleansing_tool_backend.service.user.UserService;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProcessingLogicService<T> implements IProcessingLogicService {

    @Autowired
    ProcessingLogicRepository processingLogicRepository;

    @Autowired
    Environment env;

    @Autowired
    private ExecutionRepository executionRepository;
    @Autowired
    private ProcessingLogicSymbolRepository processingLogicSymbolRepository;
    @Autowired
    private ProcessingTypeRepository processingTypeRepository;
    @Autowired
    private DuplicateRemovalRepository duplicateRemovalRepository;
    @Autowired
    private LogFilterRepository logFilterRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private ExecutionLogicRepository executionLogicRepository;

    /**
     *
     * @return
     */
    public ServiceResponseModal getProcessingLogics() {

        Sort sort = Sort.by(Sort.Direction.ASC, "id");
        List<ProcessingLogic> processingLogics = processingLogicRepository.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JProcessingLogicItemResponseModel> processingLogicItemResponseModels = processingLogics.stream()
                .map(a -> objectMapper.convertValue(a, JProcessingLogicItemResponseModel.class))
                .collect(Collectors.toList());

        JProcessingLogicListResponseModel processingLogicListResponseModel = new JProcessingLogicListResponseModel();
        processingLogicListResponseModel.data = processingLogicItemResponseModels;

        return new ServiceResponseModal(true, processingLogicListResponseModel, null, "");

    }

    public ServiceResponseModal getProcessingLogic(JProcessingLogicRequestModel processingLogicRequestModel) {

        try {
            ProcessingLogic processingLogic = processingLogicRepository.findByIdAndIsActive(processingLogicRequestModel.id, 1);
            if (processingLogic == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.PROCESSING_LOGIC_INVALID_ID.getCode()), ErrorCode.PROCESSING_LOGIC_INVALID_ID.getMessage());
            }
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JProcessingLogicResponseModel processingLogicResponseModel = objectMapper.convertValue(processingLogic, JProcessingLogicResponseModel.class);

            return new ServiceResponseModal(true, processingLogicResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

//    public ServiceResponseModal saveProcessingLogic(JProcessingLogicCreateRequestModel processingLogicCreateRequestModel) {
//
//        try {
//
//            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//            if (authentication == null || !authentication.isAuthenticated()) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_NOT_AUTHENTICATED.getCode()), ErrorCode.USER_NOT_AUTHENTICATED.getMessage());
//            }
//
//            // Get the currentUser through principal object
//            Object principal = authentication.getPrincipal();
//            User currentUser = userService.getUserByPrincipal(principal);
//
//            if (currentUser == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_NOT_FOUND.getCode()), ErrorCode.USER_NOT_FOUND.getMessage());
//            }
//
//            Execution execution = executionRepository.findByIdAndIsActive(processingLogicCreateRequestModel.executionId, 1);
//            if (execution == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.PROCESSING_LOGIC_EXECUTION_ID_IS_REQUIRED.getCode()), ErrorCode.PROCESSING_LOGIC_EXECUTION_ID_IS_REQUIRED.getMessage());
//            }
//
//            LogFilter logFilter = null;
//            if (logFilter != null) {
//                logFilter = logFilterRepository.findByIdAndIsActive(processingLogicCreateRequestModel.logFilterId, 1);
//            }
//
//            ProcessingLogicSymbol processingLogicSymbol = null;
//            if (processingLogicSymbol != null) {
//                processingLogicSymbol = processingLogicSymbolRepository.findByCode(processingLogicCreateRequestModel.processingLogicSymbolCode);
//            }
//
//            ProcessingType processingType = processingTypeRepository.findByCode(processingLogicCreateRequestModel.processingTypeCode);
//            if (processingType == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.PROCESSING_LOGIC_PROCESSING_TYPE_IS_REQUIRED.getCode()), ErrorCode.PROCESSING_LOGIC_PROCESSING_TYPE_IS_REQUIRED.getMessage());
//            }
//
//            ProcessingLogic processingLogic = new ProcessingLogic();
//            processingLogic.setExecution(execution);//
//            processingLogic.setLogFilter(logFilter);//
//            processingLogic.setProcessingLogicSymbol(processingLogicSymbol);//
//            processingLogic.setProcessingType(processingType);//
//            processingLogic.setOrderNumber(processingLogicCreateRequestModel.orderNumber);//
//            processingLogic.setIsActive(1);//
//            processingLogic.setCreatedAt(new Date());//
//            processingLogic.setCreatedBy(currentUser);//
//            processingLogic.setUpdatedAt(new Date());//
//            processingLogic.setUpdatedBy(currentUser);//
//            processingLogicRepository.save(processingLogic);
//            ObjectMapper objectMapper = new ObjectMapper();
//            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
//            JProcessingLogicResponseModel processingLogicResponseModel = objectMapper.convertValue(processingLogic, JProcessingLogicResponseModel.class);
//
//            return new ServiceResponseModal(true, processingLogicResponseModel, null, "");
//
//        } catch (Exception e) {
//            System.out.println("Error saving processing logic: "+ e);
//            e.fillInStackTrace();
//            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
//        }
//    }
public ServiceResponseModal saveProcessingLogic(List<JProcessingLogicCreateRequestModel> processingLogicCreateRequestModels) {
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

        List<JProcessingLogicResponseModel> responseList = new ArrayList<>();

        for (JProcessingLogicCreateRequestModel processingLogicCreateRequestModel : processingLogicCreateRequestModels) {
            Execution execution = executionRepository.findByIdAndIsActive(processingLogicCreateRequestModel.executionId, 1);
            if (execution == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.PROCESSING_LOGIC_EXECUTION_ID_IS_REQUIRED.getCode()), ErrorCode.PROCESSING_LOGIC_EXECUTION_ID_IS_REQUIRED.getMessage());
            }

            LogFilter logFilter = null;
            if (processingLogicCreateRequestModel.logFilterId != null) {
                logFilter = logFilterRepository.findByIdAndIsActive(processingLogicCreateRequestModel.logFilterId, 1);
            }

            ProcessingLogicSymbol processingLogicSymbol = null;
            if (processingLogicCreateRequestModel.processingLogicSymbolCode != null) {
                processingLogicSymbol = processingLogicSymbolRepository.findByCode(processingLogicCreateRequestModel.processingLogicSymbolCode);
            }

            ProcessingType processingType = processingTypeRepository.findByCode(processingLogicCreateRequestModel.processingTypeCode);
            if (processingType == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.PROCESSING_LOGIC_PROCESSING_TYPE_IS_REQUIRED.getCode()), ErrorCode.PROCESSING_LOGIC_PROCESSING_TYPE_IS_REQUIRED.getMessage());
            }

            ProcessingLogic processingLogic = new ProcessingLogic();
            processingLogic.setExecution(execution);
            processingLogic.setLogFilter(logFilter);
            processingLogic.setProcessingLogicSymbol(processingLogicSymbol);
            processingLogic.setProcessingType(processingType);
            processingLogic.setOrderNumber(processingLogicCreateRequestModel.orderNumber);
            processingLogic.setIsActive(1);
            processingLogic.setCreatedAt(new Date());
            processingLogic.setCreatedBy(currentUser);
            processingLogic.setUpdatedAt(new Date());
            processingLogic.setUpdatedBy(currentUser);
            processingLogicRepository.save(processingLogic);

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JProcessingLogicResponseModel processingLogicResponseModel = objectMapper.convertValue(processingLogic, JProcessingLogicResponseModel.class);

            responseList.add(processingLogicResponseModel);
        }

        return new ServiceResponseModal(true, responseList, null, "");

    } catch (Exception e) {
        System.out.println("Error saving processing logic: " + e);
        e.printStackTrace(); // Better than fillInStackTrace for logging
        return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
    }
    }

    /**
     * Build query string from processing logics
     * @param processingLogics List of processing logics
     * @return Query string representation
     */
    public String buildQueryStringFromProcessingLogics(List<ProcessingLogic> processingLogics) {
        if (processingLogics == null || processingLogics.isEmpty()) {
            return "";
        }

        StringBuilder queryString = new StringBuilder();
        
        for (int i = 0; i < processingLogics.size(); i++) {
            ProcessingLogic logic = processingLogics.get(i);
            
            // Add opening bracket if it's a start bracket symbol
            if (logic.getProcessingLogicSymbol() != null && 
                "START_BRACKET".equals(logic.getProcessingLogicSymbol().getCode())) {
                queryString.append("(");
            }
            
            // Add log filter condition
            if (logic.getLogFilter() != null) {
                String condition = buildConditionFromLogFilter(logic.getLogFilter());
                queryString.append(condition);
            }
            
            // Add closing bracket if it's an end bracket symbol
            if (logic.getProcessingLogicSymbol() != null && 
                "END_BRACKET".equals(logic.getProcessingLogicSymbol().getCode())) {
                queryString.append(")");
            }
            
            // Add logical operator (AND/OR) if not the last item
            if (i < processingLogics.size() - 1) {
                ProcessingLogic nextLogic = processingLogics.get(i + 1);
                if (nextLogic.getProcessingLogicSymbol() != null) {
                    String symbolCode = nextLogic.getProcessingLogicSymbol().getCode();
                    if ("AND".equals(symbolCode)) {
                        queryString.append(" AND ");
                    } else if ("OR".equals(symbolCode)) {
                        queryString.append(" OR ");
                    }
                }
            }
        }
        
        return queryString.toString();
    }

    /**
     * Build condition string from LogFilter
     * @param logFilter The log filter object
     * @return Condition string
     */
    private String buildConditionFromLogFilter(LogFilter logFilter) {
        if (logFilter == null) {
            return "";
        }

        // Only return the log string
        if (logFilter.getLogString() != null && !logFilter.getLogString().trim().isEmpty()) {
            return logFilter.getLogString();
        }
        
        return "";
    }

    public ServiceResponseModal getProcessingLogicByExecutionId(JProcessingLogicExecutionRequestModel processingLogicExecutionRequestModel) {

        try {
            Execution execution = executionRepository.findById(processingLogicExecutionRequestModel.executionId);
            if (execution == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.PROCESSING_LOGIC_EXECUTION_ID_IS_REQUIRED.getCode()), ErrorCode.PROCESSING_LOGIC_EXECUTION_ID_IS_REQUIRED.getMessage());
            }
            Sort sort = Sort.by(Sort.Direction.ASC, "orderNumber");
            List<ProcessingLogic> processingLogics = processingLogicRepository.findByExecutionIdAndIsActive(execution.getId(), 1, sort);

            if (processingLogics == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.PROCESSING_LOGIC_INVALID_ID.getCode()), ErrorCode.PROCESSING_LOGIC_INVALID_ID.getMessage());
            }

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);


            List<JProcessingLogicItemResponseModel> processingLogicItemResponseModels = processingLogics.stream()
                    .map(a -> objectMapper.convertValue(a, JProcessingLogicItemResponseModel.class))
                    .collect(Collectors.toList());
            JProcessingLogicListResponseModel processingLogicListResponseModel = new JProcessingLogicListResponseModel();
            processingLogicListResponseModel.data = processingLogicItemResponseModels;

            return new ServiceResponseModal(true, processingLogicListResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

    public ServiceResponseModal getProcessingLogicsByExecutionId(int executionId) {
        try {
            // Fetch ExecutionLogic by ID
            Execution execution = executionRepository.findById(executionId);
            if (execution == null) {
                return new ServiceResponseModal<>(false, null,
                        String.valueOf(ErrorCode.EXECUTION_LOGIC_INVALID_ID.getCode()),
                        ErrorCode.EXECUTION_LOGIC_INVALID_ID.getMessage());
            }

            // Fetch ProcessingLogics linked to ExecutionLogicId
            Sort sort = Sort.by(Sort.Direction.ASC, "orderNumber");
            List<ProcessingLogic> processingLogics =
                    processingLogicRepository.findByExecutionIdAndIsActive(execution.getId(), 1, sort);

            if (processingLogics == null || processingLogics.isEmpty()) {
                return new ServiceResponseModal<>(false, null,
                        String.valueOf(ErrorCode.PROCESSING_LOGIC_INVALID_ID.getCode()),
                        ErrorCode.PROCESSING_LOGIC_INVALID_ID.getMessage());
            }

            // Convert ProcessingLogics to Response Models
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);

            List<JProcessingLogicItemResponseModel> processingLogicItemResponseModels = processingLogics.stream()
                    .map(a -> objectMapper.convertValue(a, JProcessingLogicItemResponseModel.class))
                    .collect(Collectors.toList());

            JProcessingLogicListResponseModel processingLogicListResponseModel = new JProcessingLogicListResponseModel();
            processingLogicListResponseModel.data = processingLogicItemResponseModels;

            return new ServiceResponseModal(true, processingLogicListResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null,
                    String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()),
                    ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }


//    public ServiceResponseModal getProcessingLogicsByExecutionLogic(JProcessingLogicExecutionLogicRequestModel processingLogicExecutionLogicRequestModel) {
//
//        try {
//            ExecutionLogic executionLogic = executionLogicRepository.findByIdAndIsActive(processingLogicExecutionLogicRequestModel.executionLogicId, 1);
//            if (executionLogic == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.PROCESSING_LOGIC_EXECUTION_LOGIC_NAME_IS_REQUIRED.getCode()), ErrorCode.PROCESSING_LOGIC_EXECUTION_LOGIC_NAME_IS_REQUIRED.getMessage());
//            }
//            Sort sort = Sort.by(Sort.Direction.ASC, "orderNumber");
//            List<ProcessingLogic> processingLogics = processingLogicRepository.findByExecutionLogicIdAndIsActive(executionLogic.getId(), 1, sort);
//
//            if (processingLogics == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.PROCESSING_LOGIC_INVALID_ID.getCode()), ErrorCode.PROCESSING_LOGIC_INVALID_ID.getMessage());
//            }
//
//            ObjectMapper objectMapper = new ObjectMapper();
//            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
//
//
//            List<JProcessingLogicItemResponseModel> processingLogicItemResponseModels = processingLogics.stream()
//                    .map(a -> objectMapper.convertValue(a, JProcessingLogicItemResponseModel.class))
//                    .collect(Collectors.toList());
//            JProcessingLogicListResponseModel processingLogicListResponseModel = new JProcessingLogicListResponseModel();
//            processingLogicListResponseModel.data = processingLogicItemResponseModels;
//
//            return new ServiceResponseModal(true, processingLogicListResponseModel, null, "");
//
//        } catch (Exception e) {
//            e.fillInStackTrace();
//            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
//        }
//    }
}