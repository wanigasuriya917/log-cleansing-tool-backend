package com.sierra.log_cleansing_tool_backend.service.source;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.source.JSourceCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.source.JSourceRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.destination.JDestinationResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.source.JSourceListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.source.JSourceResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.*;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.SourceRepository;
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
public class SourceService<T> implements ISourceService {
    @Autowired
    SourceRepository sourceRepository;

    @Autowired
    Environment env;
    @Autowired
    private UserService userService;

    public ServiceResponseModal getSources() {

        List<Source> sources = sourceRepository.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JSourceResponseModel> logFilterItemResponseModels = sources.stream()
                .map(a -> objectMapper.convertValue(a, JSourceResponseModel.class))
                .collect(Collectors.toList());

        JSourceListResponseModel sourceListResponseModel = new JSourceListResponseModel();
        sourceListResponseModel.data = logFilterItemResponseModels;

        return new ServiceResponseModal(true, sourceListResponseModel, null, "");
    }

    /**
     *
     * @param sourceRequestModel
     * @return
     */
    public ServiceResponseModal getSourceById(JSourceRequestModel sourceRequestModel) {

        try {
            Source source = sourceRepository.findByIdAndIsActive(sourceRequestModel.id, 1);
            if (source == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.SOURCE_ID_IS_REQUIRED.getCode()), ErrorCode.SOURCE_ID_IS_REQUIRED.getMessage());
            }
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JSourceResponseModel sourceResponseModel = objectMapper.convertValue(source, JSourceResponseModel.class);
            return new ServiceResponseModal(true, sourceResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

    /**
     * Save the source
     * parameters are validated with not null fields
     * @param sourceCreateRequestModel
     * @return
     */
    public ServiceResponseModal saveSource(JSourceCreateRequestModel sourceCreateRequestModel) {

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

            if (sourceCreateRequestModel.name == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.SOURCE_NAME_IS_REQUIRED.getCode()), ErrorCode.SOURCE_NAME_IS_REQUIRED.getMessage());
            }

            if (sourceCreateRequestModel.uniqueIdentifier == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIQUE_IDENTIFIER_IS_REQUIRED.getCode()), ErrorCode.UNIQUE_IDENTIFIER_IS_REQUIRED.getMessage());
            }

            if (sourceCreateRequestModel.logDelimiter == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_DELIMITER_IS_REQUIRED.getCode()), ErrorCode.LOG_DELIMITER_IS_REQUIRED.getMessage());
            }

            if (sourceCreateRequestModel.stringDelimiter == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.STRING_DELIMITER_IS_REQUIRED.getCode()), ErrorCode.STRING_DELIMITER_IS_REQUIRED.getMessage());
            }

            Source source = new Source();
            source.setName(sourceCreateRequestModel.name);
            source.setUniqueIdentifier(sourceCreateRequestModel.uniqueIdentifier);
            source.setLogDelimiter(sourceCreateRequestModel.logDelimiter);
            source.setStringDelimiter(sourceCreateRequestModel.stringDelimiter);
            source.setElasticSearchIndex(sourceCreateRequestModel.elasticSearchIndex);
            source.setIsActive(1);
            source.setCreatedAt(new Date());
            source.setCreatedBy(currentUser);
            source.setUpdatedAt(new Date());
            source.setUpdatedBy(currentUser);

            sourceRepository.save(source);
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JSourceResponseModel sourceResponseModel = objectMapper.convertValue(source, JSourceResponseModel.class);

            return new ServiceResponseModal(true, sourceResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }
}