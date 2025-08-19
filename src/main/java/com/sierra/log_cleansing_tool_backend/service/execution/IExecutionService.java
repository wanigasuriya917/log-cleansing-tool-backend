package com.sierra.log_cleansing_tool_backend.service.execution;

import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.execution.JExecutionCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.execution.JExecutionListRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface IExecutionService {
    ServiceResponseModal getExecutions();
    ServiceResponseModal saveExecution(JExecutionCreateRequestModel executionCreateRequestModel);
    ServiceResponseModal getExecutionList(JExecutionListRequestModel executionListRequestModel);
}