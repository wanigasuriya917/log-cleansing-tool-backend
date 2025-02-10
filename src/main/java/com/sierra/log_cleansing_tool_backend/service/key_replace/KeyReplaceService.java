package com.sierra.log_cleansing_tool_backend.service.key_replace;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.key_replace.JKeyReplaceCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.key_replace.JKeyReplaceRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.key_replace.JKeyReplaceItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.key_replace.JKeyReplaceListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.key_replace.JKeyReplaceResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.*;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.DestinationRepository;
import com.sierra.log_cleansing_tool_backend.repository.KeyReplaceRepository;
import com.sierra.log_cleansing_tool_backend.service.user.IUserService;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class KeyReplaceService<T> implements IKeyReplaceService {

    @Autowired
    KeyReplaceRepository keyReplaceRepository;
    @Autowired
    Environment env;
    @Autowired
    private IUserService userService;
    @Autowired
    private DestinationRepository destinationRepository;

    /**
     *
     * @return
     */
    public ServiceResponseModal getKeyReplaces() {

        Sort sort = Sort.by(Sort.Direction.ASC, "createdAt");
        List<KeyReplace> keyReplaces = keyReplaceRepository.getKeyReplaceByIsActive(1, sort);
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JKeyReplaceItemResponseModel> keyReplaceItemResponseModels = keyReplaces.stream()
                .map(a -> objectMapper.convertValue(a, JKeyReplaceItemResponseModel.class))
                .collect(Collectors.toList());

        JKeyReplaceListResponseModel keyReplaceListResponseModel = new JKeyReplaceListResponseModel();
        keyReplaceListResponseModel.data = keyReplaceItemResponseModels;

        return new ServiceResponseModal(true, keyReplaceListResponseModel, null, "");

    }

    /**
     *
     * @param keyReplaceRequestModel
     * @return
     */
    public ServiceResponseModal getKeyReplace(JKeyReplaceRequestModel keyReplaceRequestModel) {

        try {
            KeyReplace keyReplace = keyReplaceRepository.findByKeyNameAndIsActive(keyReplaceRequestModel.keyName, 1);
//            System.out.println("keyReplace" + keyReplace);
            if (keyReplace == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.KEY_REPLACE_INVALID_KEY_NAME.getCode()), ErrorCode.KEY_REPLACE_INVALID_KEY_NAME.getMessage());
            }
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JKeyReplaceResponseModel keyReplaceResponseModel = objectMapper.convertValue(keyReplace, JKeyReplaceResponseModel.class);

            return new ServiceResponseModal(true, keyReplaceResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

    /**
     * Save the key replace
     * parameters are validated
     * @param keyReplaceCreateRequestModel
     * @return
     */
    public ServiceResponseModal saveKeyReplace(JKeyReplaceCreateRequestModel keyReplaceCreateRequestModel) {

        try {

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_NOT_AUTHENTICATED.getCode()), ErrorCode.USER_NOT_AUTHENTICATED.getMessage());
            }

            // Get the currentUser through principal object
            Object principal = authentication.getPrincipal();
            User currentUser = userService.getUserByPrincipal(principal);
            //System.out.println("hhhhhhhhhhhh");

            if (currentUser == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_NOT_FOUND.getCode()), ErrorCode.USER_NOT_FOUND.getMessage());
            }

            Destination destination = destinationRepository.findByName(keyReplaceCreateRequestModel.destinationName);
            if (destination == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.KEY_REPLACE_DESTINATION_IS_REQUIRED.getCode()), ErrorCode.KEY_REPLACE_DESTINATION_IS_REQUIRED.getMessage());
            }

            if (keyReplaceCreateRequestModel.keyName == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.KEY_REPLACE_KEY_NAME_IS_REQUIRED.getCode()), ErrorCode.KEY_REPLACE_KEY_NAME_IS_REQUIRED.getMessage());
            }

            if (keyReplaceCreateRequestModel.keyReplaceBy == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.KEY_REPLACE_KEY_REPLACE_BY_IS_REQUIRED.getCode()), ErrorCode.KEY_REPLACE_KEY_REPLACE_BY_IS_REQUIRED.getMessage());
            }

            KeyReplace keyReplace = new KeyReplace();
            keyReplace.setDestination(destination);
            keyReplace.setKeyName(keyReplaceCreateRequestModel.keyName);
            keyReplace.setKeyReplaceBy(keyReplaceCreateRequestModel.keyReplaceBy);
            keyReplace.setIsActive(1);
            keyReplace.setCreatedAt(new Date());
            keyReplace.setCreatedBy(currentUser);
            keyReplace.setUpdatedAt(new Date());
            keyReplace.setUpdatedBy(currentUser);

            keyReplaceRepository.save(keyReplace);
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JKeyReplaceResponseModel keyReplaceResponseModel = objectMapper.convertValue(keyReplace, JKeyReplaceResponseModel.class);

            return new ServiceResponseModal(true, keyReplaceResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }
}