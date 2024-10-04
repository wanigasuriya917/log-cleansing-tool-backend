package com.sierra.log_cleansing_tool_backend.service.execution;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.execution.JExecutionResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.include_exclude.JIncludeExcludeListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.include_exclude.JIncludeExcludeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.Execution;
import com.sierra.log_cleansing_tool_backend.models.db_models.IncludeExclude;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.ExecutionRepository;
import com.sierra.log_cleansing_tool_backend.repository.IncludeExcludeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExecutionService<T> implements IExecutionService {

    @Autowired
    ExecutionRepository executionRepository;

    @Autowired
    Environment env;
    public ServiceResponseModal getExecutions() {
        List<Execution> executions = executionRepository.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JExecutionResponseModel> logFilterItemResponseModels = executions.stream()
                .map(a -> objectMapper.convertValue(a, JExecutionResponseModel.class))
                .collect(Collectors.toList());

        JExecutionListResponseModel executionListResponseModel = new JExecutionListResponseModel();
        executionListResponseModel.data = logFilterItemResponseModels;

        return new ServiceResponseModal(true, executionListResponseModel, null, "");
    }
}
