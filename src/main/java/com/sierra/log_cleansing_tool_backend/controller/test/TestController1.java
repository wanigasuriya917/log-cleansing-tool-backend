package com.sierra.log_cleansing_tool_backend.controller.test;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController1 {
    @GetMapping("/v1/test2")
    public ResponseEntity<String> test2() {
        return ResponseEntity.ok("(1&2)OR3&5OR4");
    }
}