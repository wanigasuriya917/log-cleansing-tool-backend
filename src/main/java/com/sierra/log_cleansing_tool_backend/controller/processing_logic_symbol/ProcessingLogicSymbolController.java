package com.sierra.log_cleansing_tool_backend.controller.processing_logic_symbol;

import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.processing_logic_symbol.IProcessingLogicSymbolService;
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
public class ProcessingLogicSymbolController {

    @Autowired
    IProcessingLogicSymbolService processingLogicSymbolService;

    @GetMapping("/v1/processing_logic_symbols")
    public ResponseEntity<Map<String, Object>> getProcessingLogicSymbols() {
        try {
            ServiceResponseModal response = processingLogicSymbolService.getProcessingLogicSymbols();
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }

}