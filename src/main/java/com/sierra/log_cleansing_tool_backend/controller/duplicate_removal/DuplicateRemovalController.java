package com.sierra.log_cleansing_tool_backend.controller.duplicate_removal;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.duplicate_removal.JDuplicateRemovalRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.key_replace.JKeyReplaceRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.duplicate_removal.IDuplicateRemovalService;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DuplicateRemovalController {

    @Autowired
    IDuplicateRemovalService duplicateRemovalService;

    @GetMapping("/v1/duplicate_removals")
    public ResponseEntity<Map<String, Object>> getDuplicateRemovals() {
        try {
            ServiceResponseModal response = duplicateRemovalService.getDuplicateRemovals();
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
    @GetMapping("/v1/duplicate_removal")
    public ResponseEntity<Map<String, Object>> getDuplicationRemoval(@RequestParam Map<String, Object> parameters) {
        System.out.println("NIMKI");
        try {
            System.out.println(parameters);
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JDuplicateRemovalRequestModel duplicateRemovalRequestModel = objectMapper.convertValue(parameters, JDuplicateRemovalRequestModel.class);
            if (duplicateRemovalRequestModel.countSendIndex == null) {
                return JsonUtil.generateResponseEntity(false, ErrorCode.DUPLICATE_REMOVAL_INVALID_INDEX, ErrorCode.DUPLICATE_REMOVAL_INVALID_INDEX.getMessage());
            }
            ServiceResponseModal response = duplicateRemovalService.getDuplicateRemovalByIndex(duplicateRemovalRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }


}