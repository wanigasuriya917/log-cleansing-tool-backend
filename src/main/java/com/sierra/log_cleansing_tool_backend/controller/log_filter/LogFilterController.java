package com.sierra.log_cleansing_tool_backend.controller.log_filter;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.*;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.log_filter.ILogFilterService;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class LogFilterController {

    @Autowired
    ILogFilterService logFilterService;

    @GetMapping("/v1/log_filters")
    public ResponseEntity<Map<String, Object>> getLogFilters(@RequestParam Map<String, Object> parameters) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JLogFilterListRequestModel logFilterListRequestModel = objectMapper.convertValue(parameters, JLogFilterListRequestModel.class);
            ServiceResponseModal response = logFilterService.getLogFilters();
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @GetMapping("/v1/log_filter")
    public ResponseEntity<Map<String, Object>> getLogFilter(@RequestParam Map<String, Object> parameters) {
        try {

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JLogFilterRequestModel logFilterRequestModel = objectMapper.convertValue(parameters, JLogFilterRequestModel.class);
            if (logFilterRequestModel.id == 0) {
                return JsonUtil.generateResponseEntity(false, ErrorCode.LOG_FILTER_ID_IS_REQUIRED, null);
            }
            ServiceResponseModal response = logFilterService.getLogFilter(logFilterRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @GetMapping("/v1/log_filter_string")
    public ResponseEntity<Map<String, Object>> getLogFilterString(@RequestParam Map<String, Object> parameters) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JLogFilterRequestModel logFilterRequestModel = objectMapper.convertValue(parameters, JLogFilterRequestModel.class);
            if (logFilterRequestModel.logString == null) {
                return JsonUtil.generateResponseEntity(false, ErrorCode.LOG_FILTER_LOG_STRING_IS_REQUIRED, ErrorCode.LOG_FILTER_LOG_STRING_IS_REQUIRED.getMessage());
            }
            ServiceResponseModal response = logFilterService.getLogFilterString(logFilterRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @PostMapping("/v1/log_filter")
    public ResponseEntity<Map<String, Object>> saveLogFilter(@RequestBody Map<String, Object> payload) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JLogFilterCreateRequestModel logFilterCreateRequestModel = objectMapper.convertValue(payload, JLogFilterCreateRequestModel.class);
            ServiceResponseModal response = logFilterService.saveLogFilter(logFilterCreateRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false,  String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @PutMapping("/v1/log_filter_update")
    public ResponseEntity<Map<String, Object>> updateLogFilter(@RequestBody Map<String, Object> payload) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JLogFilterUpdateRequestModel logFilterUpdateRequestModel = objectMapper.convertValue(payload, JLogFilterUpdateRequestModel.class);
            ServiceResponseModal response = logFilterService.updateLogFilter(logFilterUpdateRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false,  String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @PutMapping("/v1/log_filter_delete")
    public ResponseEntity<Map<String, Object>> deleteLogFilter(@RequestBody Map<String, Object> payload) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JLogFilterDeleteRequestModel logFilterDeleteRequestModel = objectMapper.convertValue(payload, JLogFilterDeleteRequestModel.class);
            ServiceResponseModal response = logFilterService.deleteLogFilter(logFilterDeleteRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false,  String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
}