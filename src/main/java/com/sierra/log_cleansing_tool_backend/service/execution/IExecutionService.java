package com.sierra.log_cleansing_tool_backend.service.execution;

import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface IExecutionService {
    ServiceResponseModal getExecutions();
}