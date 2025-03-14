package com.sierra.log_cleansing_tool_backend.controller.source;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.source.JSourceCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.source.JSourceRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.exact_like.IExactLikeService;
import com.sierra.log_cleansing_tool_backend.service.filter_type.IFilterTypeService;
import com.sierra.log_cleansing_tool_backend.service.source.ISourceService;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class SourceController {
    @Autowired
    ISourceService sourceService;

    @GetMapping("/v1/sources")
    public ResponseEntity<Map<String, Object>> getSources() {
        try {
            ServiceResponseModal response = sourceService.getSources();
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @GetMapping("/v1/source")
    public ResponseEntity<Map<String, Object>> getSource(@RequestParam Map<String, Object> parameters) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JSourceRequestModel sourceRequestModel = objectMapper.convertValue(parameters, JSourceRequestModel.class);
            if (sourceRequestModel.id == 0) {
                return JsonUtil.generateResponseEntity(false, ErrorCode.SOURCE_ID_IS_REQUIRED, ErrorCode.SOURCE_ID_IS_REQUIRED.getMessage());
            }
            ServiceResponseModal response = sourceService.getSourceById(sourceRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @PostMapping("/v1/source")
    public ResponseEntity<Map<String, Object>> saveSource(@RequestBody Map<String, Object> payload) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JSourceCreateRequestModel sourceCreateRequestModel = objectMapper.convertValue(payload, JSourceCreateRequestModel.class);
            ServiceResponseModal response = sourceService.saveSource(sourceCreateRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false,  String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
}