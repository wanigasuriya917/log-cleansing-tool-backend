package com.sierra.log_cleansing_tool_backend.controller.processing_type;

import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.processing_type.IProcessingTypeService;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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

}
