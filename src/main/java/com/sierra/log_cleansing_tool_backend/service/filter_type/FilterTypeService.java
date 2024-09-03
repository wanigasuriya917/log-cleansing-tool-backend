package com.sierra.log_cleansing_tool_backend.service.filter_type;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.filter_type.JFilterTypeListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.filter_type.JFilterTypeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.FilterType;
import com.sierra.log_cleansing_tool_backend.models.db_models.LogFilter;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.FilterTypeRepository;
import com.sierra.log_cleansing_tool_backend.repository.LogFilterRepository;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FilterTypeService<T> implements IFilterTypeService {

    @Autowired
    FilterTypeRepository filterTypeRepository;

    @Autowired
    Environment env;

    public ServiceResponseModal getFilterTypes() {

        List<FilterType> filterTypes = filterTypeRepository.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JFilterTypeResponseModel> logFilterItemResponseModels = filterTypes.stream()
                .map(a -> objectMapper.convertValue(a, JFilterTypeResponseModel.class))
                .collect(Collectors.toList());

        JFilterTypeListResponseModel filterTypeListResponseModel = new JFilterTypeListResponseModel();
        filterTypeListResponseModel.data = logFilterItemResponseModels;

        return new ServiceResponseModal(true, filterTypeListResponseModel, null, "");

    }
}
