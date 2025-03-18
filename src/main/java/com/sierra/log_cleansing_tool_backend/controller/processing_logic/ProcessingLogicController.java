package com.sierra.log_cleansing_tool_backend.controller.processing_logic;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicExecutionRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicListRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.processing_logic.IProcessingLogicService;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProcessingLogicController {

    private static final Logger logger = LoggerFactory.getLogger(ProcessingLogicController.class);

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

    @GetMapping("/v1/processing_logic")
    public ResponseEntity<Map<String, Object>> getProcessingLogic(@RequestParam Map<String, Object> parameters) {
        try {
            logger.info("Received parameters: {}", parameters);
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JProcessingLogicRequestModel processingLogicRequestModel = objectMapper.convertValue(parameters, JProcessingLogicRequestModel.class);
            logger.info("Processing Logic Request Model: {}", processingLogicRequestModel);
            if (processingLogicRequestModel.id == 0) {
                return JsonUtil.generateResponseEntity(false, ErrorCode.PROCESSING_LOGIC_ID_IS_REQUIRED, null);
            }
            ServiceResponseModal response = processingLogicService.getProcessingLogic(processingLogicRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            logger.error("Exception occurred while getting processing logic: ", ex);
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

//    @PostMapping("/v1/processing_logic")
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

    @PostMapping("/v1/processing_logic")
    public ResponseEntity<Map<String, Object>> saveProcessingLogic(@RequestBody List<Map<String, Object>> payload) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

            List<JProcessingLogicCreateRequestModel> processingLogicCreateRequestModels = new ArrayList<>();

            for (Map<String, Object> item : payload) {
                JProcessingLogicCreateRequestModel model = objectMapper.convertValue(item, JProcessingLogicCreateRequestModel.class);
                processingLogicCreateRequestModels.add(model);
            }

            ServiceResponseModal response = processingLogicService.saveProcessingLogic(processingLogicCreateRequestModels);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @GetMapping("/v1/processing_logic_execution")
    public ResponseEntity<Map<String, Object>> getProcessingLogicByExecutionId(@RequestParam Map<String, Object> parameters) {
        try {

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JProcessingLogicExecutionRequestModel processingLogicExecutionRequestModel = objectMapper.convertValue(parameters, JProcessingLogicExecutionRequestModel.class);
            ServiceResponseModal response = processingLogicService.getProcessingLogicByExecutionId(processingLogicExecutionRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);

        } catch (Exception ex) {
            logger.error("Exception occurred while getting processing logic: ", ex);
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
}