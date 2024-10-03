package com.sierra.log_cleansing_tool_backend.controller.include_exclude;

import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.include_exclude.IIncludeExcludeService;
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
public class IncludeExcludeController {
    @Autowired
    IIncludeExcludeService includeExcludeService;

    @GetMapping("/v1/include_exclude_types")
    public ResponseEntity<Map<String, Object>> getIncludeExcludeTypes() {
        try {
            ServiceResponseModal response = includeExcludeService.getIncludeExcludes();
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
}
