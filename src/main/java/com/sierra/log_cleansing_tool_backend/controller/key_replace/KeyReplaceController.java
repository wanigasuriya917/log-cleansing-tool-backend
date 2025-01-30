package com.sierra.log_cleansing_tool_backend.controller.key_replace;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.key_replace.JKeyReplaceCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.key_replace.JKeyReplaceListRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.key_replace.JKeyReplaceRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.key_replace.IKeyReplaceService;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class KeyReplaceController {

    @Autowired
    IKeyReplaceService keyReplaceService;

    @GetMapping("/v1/key_replaces")
    public ResponseEntity<Map<String, Object>> getKeyReplaces(@RequestParam Map<String, Object> parameters) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JKeyReplaceListRequestModel keyReplaceListRequestModel = objectMapper.convertValue(parameters, JKeyReplaceListRequestModel.class);
            ServiceResponseModal response = keyReplaceService.getKeyReplaces();
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @GetMapping("/v1/key_replace")
    public ResponseEntity<Map<String, Object>> getKeyReplace(@RequestParam Map<String, Object> parameters) {
        try {

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JKeyReplaceRequestModel keyReplaceRequestModel = objectMapper.convertValue(parameters, JKeyReplaceRequestModel.class);
            if (keyReplaceRequestModel.keyName == null) {
                return JsonUtil.generateResponseEntity(false, ErrorCode.KEY_REPLACE_KEY_NAME_IS_REQUIRED, ErrorCode.KEY_REPLACE_KEY_NAME_IS_REQUIRED.getMessage());
            }
            ServiceResponseModal response = keyReplaceService.getKeyReplace(keyReplaceRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @PostMapping("/v1/key_replace")
    public ResponseEntity<Map<String, Object>> saveKeyReplace(@RequestBody Map<String, Object> payload) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JKeyReplaceCreateRequestModel keyReplaceCreateRequestModel = objectMapper.convertValue(payload, JKeyReplaceCreateRequestModel.class);
            ServiceResponseModal response = keyReplaceService.saveKeyReplace(keyReplaceCreateRequestModel);
            //System.out.println("hhhhhhhhhhhh");
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            //System.out.println("IIIIIIIIIIIIIIII");
            return JsonUtil.generateResponseEntity(false,  String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
}