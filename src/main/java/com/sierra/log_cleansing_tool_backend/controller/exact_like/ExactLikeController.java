package com.sierra.log_cleansing_tool_backend.controller.exact_like;

import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.service.exact_like.IExactLikeService;
import com.sierra.log_cleansing_tool_backend.service.filter_type.IFilterTypeService;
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
public class ExactLikeController {
    @Autowired
    IExactLikeService exactLikeService;

    @GetMapping("/v1/exact_like_types")
    public ResponseEntity<Map<String, Object>> getExactLikeTypes() {
        try {
            ServiceResponseModal response = exactLikeService.getExactLikes();
            return JsonUtil.generateResponseEntity(response.status, response.errorCode, response.message, response.content);
        } catch (Exception ex) {
            return JsonUtil.generateResponseEntity(false, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION), ex.getMessage(), null);
        }
    }
}
