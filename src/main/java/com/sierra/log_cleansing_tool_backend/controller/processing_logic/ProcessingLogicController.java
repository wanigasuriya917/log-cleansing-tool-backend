package com.sierra.log_cleansing_tool_backend.controller.processing_logic;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicListRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.processing_logic.IProcessingLogicService;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

//    @PostMapping("/v1/processing_logics")
//    public ResponseEntity<Map<String, Object>> saveProcessingLogic(@RequestBody Map<String, Object> payload) {
//        try {
//            ObjectMapper objectMapper = new ObjectMapper();
//            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//            JProcessingLogicCreateRequestModel processingLogicCreateRequestModel = objectMapper.convertValue(payload, JProcessingLogicCreateRequestModel.class);
//            ServiceResponseModal response = processingLogicService.saveProcessingLogic(processingLogicCreateRequestModel);
//            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
//        } catch (Exception ex) {
//            return JsonUtil.generateResponseEntity(false,  String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
//        }
//    }

//    @PostMapping("/v1/processing_logic")
//    public ResponseEntity<Map<String, Object>> saveProcessingLogic(@RequestBody Map<String, Object> payload) {
//        System.out.println("ExactLike: " );
//        try {
//            ObjectMapper objectMapper = new ObjectMapper();
//            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//            JProcessingLogicCreateRequestModel processingLogicCreateRequestModel = objectMapper.convertValue(payload, JProcessingLogicCreateRequestModel.class);
//            ServiceResponseModal response = processingLogicService.saveProcessingLogic(processingLogicCreateRequestModel);
//            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
//        } catch (Exception ex) {
//            return JsonUtil.generateResponseEntity(false,  String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
//        }
//    }
}