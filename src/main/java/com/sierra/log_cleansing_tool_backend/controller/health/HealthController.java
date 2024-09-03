package com.sierra.log_cleansing_tool_backend.controller.health;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import com.sierra.log_cleansing_tool_backend.utility.JsonUtil;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/v1/health")
    public ResponseEntity<Map<String, Object>> index() {
        return JsonUtil.generateResponseEntity(true, String.valueOf(ErrorCode.NO_ERROR), "OK", "Greetings from Spring Boot Log Cleansing Tool Backend API Application, Version: v1");
    }
}
