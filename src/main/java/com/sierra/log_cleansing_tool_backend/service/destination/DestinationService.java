package com.sierra.log_cleansing_tool_backend.service.destination;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.destination.JDestinationItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.destination.JDestinationListResponseModel;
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
import com.sierra.log_cleansing_tool_backend.repository.*;
import com.sierra.log_cleansing_tool_backend.repository.DestinationRepository;
import com.sierra.log_cleansing_tool_backend.service.user.IUserService;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.core.env.Environment;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DestinationService<T> implements IDestinationService {

    @Autowired
    DestinationRepository destinationRepository;

    @Autowired
    Environment env;

    @Autowired
    private IUserService userService;
    @Autowired
    private ExecutionRepository executionRepository;
    @Autowired
    private ExecutionLogicRepository executionLogicRepository;
    @Autowired
    private SourceRepository sourceRepository;
    @Autowired
    private DuplicateRemovalRepository duplicateRemovalRepository;
    @Autowired
    private ProcessingLogicRepository processingLogicRepository;
    @Autowired
    private ProcessingLogicService processingLogicService;


    /**
     * @return
     */
    public ServiceResponseModal getDestinations() {

        Sort sort = Sort.by(Sort.Direction.ASC, "createdAt");
        List<Destination> destinations = destinationRepository.getDestinationByIsActive(1, sort);
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JDestinationItemResponseModel> destinationItemResponseModels = destinations.stream()
                .map(a -> objectMapper.convertValue(a, JDestinationItemResponseModel.class))
                .collect(Collectors.toList());

        JDestinationListResponseModel destinationListResponseModel = new JDestinationListResponseModel();
        destinationListResponseModel.data = destinationItemResponseModels;

        return new ServiceResponseModal(true, destinationListResponseModel, null, "");

    }

    //Get Execution Logic by the source through destination
    public ServiceResponseModal getExecutionsForSource(int sourceId, int isActive) {
        try {
            List<Execution> executions = destinationRepository.getExecutionsForSource(sourceId, 1);

            if (executions.isEmpty()) {
                return new ServiceResponseModal(false, null,
                        "No execution found for source id: " + sourceId, "NOT_FOUND");
            }

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);

            List<JExecutionWithProcessingLogicsResponseModel> executionListResponseModels = executions.stream()
                    .map(execution -> {
                        JExecutionWithProcessingLogicsResponseModel executionModel = objectMapper.convertValue(execution, JExecutionWithProcessingLogicsResponseModel.class);
                        
                        // Get processing logics for this execution ordered by order_number
                        Sort sort = Sort.by(Sort.Direction.ASC, "orderNumber");
                        List<ProcessingLogic> processingLogics = processingLogicRepository.findByExecutionIdAndIsActive(execution.getId(), 1, sort);
                        
                        List<JProcessingLogicSimplifiedResponseModel> processingLogicModels = processingLogics.stream()
                                .map(pl -> objectMapper.convertValue(pl, JProcessingLogicSimplifiedResponseModel.class))
                                .collect(Collectors.toList());
                        
                        executionModel.processingLogics = processingLogicModels;
                        
                        // Build query string from processing logics
                        String queryString = processingLogicService.buildQueryStringFromProcessingLogics(processingLogics);
                        executionModel.queryString = queryString;
                        return executionModel;
                    })
                    .collect(Collectors.toList());

            JExecutionWithProcessingLogicsListResponseModel executionListResponseModel = new JExecutionWithProcessingLogicsListResponseModel();
            executionListResponseModel.data = executionListResponseModels;

            return new ServiceResponseModal(true, executionListResponseModel, null, "");

        } catch (Exception e) {
            return new ServiceResponseModal(false, null,
                    "Failed to fetch execution logic", "INTERNAL_SERVER_ERROR");
        }
    }

    /**
     * @param destinationRequestModel
     * @return
     */
    public ServiceResponseModal getDestination(JDestinationRequestModel destinationRequestModel) {

        try {
            Destination destination = destinationRepository.findByIdAndIsActive(destinationRequestModel.id, 1);
            if (destination == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.DESTINATION_INVALID_ID.getCode()), ErrorCode.DESTINATION_INVALID_ID.getMessage());
            }
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JDestinationItemResponseModel destinationItemResponseModel = objectMapper.convertValue(destination, JDestinationItemResponseModel.class);
            System.out.println(destination);
            return new ServiceResponseModal(true, destinationItemResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

    /**
     * Save the destination
     * parameters are validated
     *
     * @param destinationCreateRequestModel
     * @return
     */
    public ServiceResponseModal saveDestination(JDestinationCreateRequestModel destinationCreateRequestModel) {

        try {
            System.out.println("DestinationName"+destinationCreateRequestModel.name);
            System.out.println("DestinationExecutionId"+destinationCreateRequestModel.executionId);
            System.out.println("DestinationSourceId"+destinationCreateRequestModel.sourceId);
            System.out.println("DestinationUniqueFileName"+destinationCreateRequestModel.uniqueFileName);
            System.out.println("DestinationDRI"+destinationCreateRequestModel.duplicateRemovalIndex);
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

            if (destinationCreateRequestModel.name == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.DESTINATION_NAME_REQUIRED.getCode()), ErrorCode.DESTINATION_NAME_REQUIRED.getMessage());
            }

            if (destinationCreateRequestModel.uniqueFileName == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.DESTINATION_UNIQUE_FILE_NAME_REQUIRED.getCode()), ErrorCode.DESTINATION_UNIQUE_FILE_NAME_REQUIRED.getMessage());
            }

            if (destinationCreateRequestModel.executionId == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.DESTINATION_EXECUTION_ID_REQUIRED.getCode()), ErrorCode.DESTINATION_EXECUTION_ID_REQUIRED.getMessage());
            }
            Execution execution = executionRepository.findByIdAndIsActive(destinationCreateRequestModel.executionId, 1);

            if (destinationCreateRequestModel.sourceId == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.DESTINATION_SOURCE_ID_REQUIRED.getCode()), ErrorCode.DESTINATION_SOURCE_ID_REQUIRED.getMessage());
            }
            Source source = sourceRepository.findByIdAndIsActive(destinationCreateRequestModel.sourceId, 1);

//            if (destinationCreateRequestModel.duplicateRemovalIndex == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.DESTINATION_SOURCE_NAME_REQUIRED.getCode()), ErrorCode.DESTINATION_SOURCE_NAME_REQUIRED.getMessage());
//            }
//            DuplicateRemoval duplicateRemoval = duplicateRemovalRepository.findByCountSendIndex(destinationCreateRequestModel.duplicateRemovalIndex);

            DuplicateRemoval duplicateRemoval = null;
            if (destinationCreateRequestModel.duplicateRemovalIndex != null) {
                duplicateRemoval = duplicateRemovalRepository.findByCountSendIndex(destinationCreateRequestModel.duplicateRemovalIndex);
            }

            Destination destination = new Destination();
            destination.setName(destinationCreateRequestModel.name);
            destination.setUniqueFileName(destinationCreateRequestModel.uniqueFileName);
            destination.setExecution(execution);
            destination.setSource(source);
            if(duplicateRemoval != null) {
                destination.setDuplicateRemoval(duplicateRemoval);
            }
            destination.setIsActive(1);
            destination.setCreatedAt(new Date());
            destination.setCreatedBy(currentUser);
            destination.setUpdatedAt(new Date());
            destination.setUpdatedBy(currentUser);
            destinationRepository.save(destination);
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JDestinationResponseModel destinationResponseModel = objectMapper.convertValue(destination, JDestinationResponseModel.class);
            System.out.println("Destination"+destination);
            return new ServiceResponseModal(true, destinationResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

}