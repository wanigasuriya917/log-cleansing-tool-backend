package com.sierra.log_cleansing_tool_backend.controller.execution;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.execution.JExecutionCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.execution.JExecutionListRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.execution.IExecutionService;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ExecutionController {
    @Autowired
    IExecutionService executionService;

    @GetMapping("/v1/executions")
    public ResponseEntity<Map<String, Object>> getExecutions() {
        try {
            ServiceResponseModal response = executionService.getExecutions();
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @PostMapping("/v1/execution")
    public ResponseEntity<Map<String, Object>> saveExecution(@RequestBody Map<String, Object> payload) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JExecutionCreateRequestModel executionCreateRequestModel = objectMapper.convertValue(payload, JExecutionCreateRequestModel.class);
            ServiceResponseModal response = executionService.saveExecution(executionCreateRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false,  String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @GetMapping("/v1/executions/list")
    public ResponseEntity<Map<String, Object>> getExecutionsList(@RequestParam Map<String, Object> parameters) {
        try {
            // Add default values if parameters are missing
            if (!parameters.containsKey("offset")) {
                parameters.put("offset", 0);
            }
            if (!parameters.containsKey("limit")) {
                parameters.put("limit", 10);
            }
            
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JExecutionListRequestModel executionListRequestModel = objectMapper.convertValue(parameters, JExecutionListRequestModel.class);
            ServiceResponseModal response = executionService.getExecutionList(executionListRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            ex.printStackTrace(); // Add this for debugging
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
}