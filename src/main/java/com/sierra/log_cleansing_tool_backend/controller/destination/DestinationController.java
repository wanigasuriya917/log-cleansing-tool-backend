package com.sierra.log_cleansing_tool_backend.controller.destination;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationListRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.destination.IDestinationService;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DestinationController {

    @Autowired
    IDestinationService destinationService;

    @GetMapping("/v1/destinations")
    public ResponseEntity<Map<String, Object>> getDestinations(@RequestParam Map<String, Object> parameters) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JDestinationListRequestModel destinationListRequestModel = objectMapper.convertValue(parameters, JDestinationListRequestModel.class);
            ServiceResponseModal response = destinationService.getDestinations();
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @GetMapping("/v1/destination")
    public ResponseEntity<Map<String, Object>> getDestination(@RequestParam Map<String, Object> parameters) {
        try {

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JDestinationRequestModel destinationRequestModel = objectMapper.convertValue(parameters, JDestinationRequestModel.class);
            if (destinationRequestModel.id == 0) {
                return JsonUtil.generateResponseEntity(false, ErrorCode.DESTINATION_ID_REQUIRED, ErrorCode.DESTINATION_ID_REQUIRED.getMessage());
            }
            ServiceResponseModal response = destinationService.getDestination(destinationRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

    @PostMapping("/v1/destination")
    public ResponseEntity<Map<String, Object>> saveDestination(@RequestBody Map<String, Object> payload) {
        try {
            //System.out.println("Current User: " );
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            JDestinationCreateRequestModel destinationCreateRequestModel = objectMapper.convertValue(payload, JDestinationCreateRequestModel.class);
            ServiceResponseModal response = destinationService.saveDestination(destinationCreateRequestModel);
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false,  String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
}