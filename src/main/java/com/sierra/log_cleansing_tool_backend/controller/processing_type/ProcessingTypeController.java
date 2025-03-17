package com.sierra.log_cleansing_tool_backend.controller.processing_type;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.duplicate_removal.JDuplicateRemovalRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_type.JProcessingTypeRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.processing_type.IProcessingTypeService;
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
public class ProcessingTypeController {

    @Autowired
    IProcessingTypeService processingTypeService;

    @GetMapping("/v1/processing_types")
    public ResponseEntity<Map<String, Object>> getProcessingTypes() {
        try {
            ServiceResponseModal response = processingTypeService.getProcessingTypes();
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
    @GetMapping("/v1/processing_type")
    public ResponseEntity<Map<String, Object>> getProcessingType(@RequestParam Map<String, Object> parameters) {
        try {
            System.out.println("PT"+parameters);
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JProcessingTypeRequestModel processingTypeRequestModel = objectMapper.convertValue(parameters, JProcessingTypeRequestModel.class);
            if (processingTypeRequestModel.code == null) {
                return JsonUtil.generateResponseEntity(false, ErrorCode.PROCESSING_TYPE_CODE_REQUIRED, ErrorCode.PROCESSING_TYPE_CODE_REQUIRED.getMessage());
            }
            ServiceResponseModal response = processingTypeService.getProcessingTypeByCode(processingTypeRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
}
