package com.sierra.log_cleansing_tool_backend.controller.processing_logic;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterListRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicListRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic.JProcessingLogicListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.processing_logic.IProcessingLogicService;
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
public class ProcessingLogicController {

    @Autowired
    IProcessingLogicService processingLogicService;

    @GetMapping("/v1/processing_logics")
    public ResponseEntity<Map<String, Object>> getProcessingLogics(@RequestParam Map<String, Object> parameters) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JProcessingLogicListRequestModel processingLogicListRequestModel = objectMapper.convertValue(parameters, JProcessingLogicListRequestModel.class);
            ServiceResponseModal response = processingLogicService.getProcessingLogics();
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
}