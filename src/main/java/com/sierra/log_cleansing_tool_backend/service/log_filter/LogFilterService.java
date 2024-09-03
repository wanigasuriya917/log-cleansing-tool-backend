package com.sierra.log_cleansing_tool_backend.service.log_filter;

import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.LogFilter;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.LogFilterRepository;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LogFilterService<T> implements ILogFilterService {

    @Autowired
    LogFilterRepository logFilterRepository;

    @Autowired
    Environment env;

    public ServiceResponseModal getLogFilters() {

        Sort sort = Sort.by(Sort.Direction.ASC, "createdAt");
        List<LogFilter> logFilters = logFilterRepository.getLogFilterByIsActive(1, sort);
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JLogFilterModel> logFilterModels = logFilters.stream()
                .map(a -> objectMapper.convertValue(a, JLogFilterModel.class))
                .collect(Collectors.toList());

        JLogFilterListResponseModel logFilterListResponseModel = new JLogFilterListResponseModel();
        logFilterListResponseModel.data = logFilterModels;

        return new ServiceResponseModal(true, logFilterListResponseModel, null, "");

    }

}
