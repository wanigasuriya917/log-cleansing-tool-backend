package com.sierra.log_cleansing_tool_backend.service.log_filter;

import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.FilterType;
import com.sierra.log_cleansing_tool_backend.models.db_models.LogFilter;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.FilterTypeRepository;
import com.sierra.log_cleansing_tool_backend.repository.LogFilterRepository;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LogFilterService<T> implements ILogFilterService {

    @Autowired
    LogFilterRepository logFilterRepository;

    @Autowired
    Environment env;

    @Autowired
    private FilterTypeRepository filterTypeRepository;

    /**
     *
     * @return
     */
    public ServiceResponseModal getLogFilters() {

        Sort sort = Sort.by(Sort.Direction.ASC, "createdAt");
        List<LogFilter> logFilters = logFilterRepository.getLogFilterByIsActive(1, sort);
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JLogFilterItemResponseModel> logFilterItemResponseModels = logFilters.stream()
                .map(a -> objectMapper.convertValue(a, JLogFilterItemResponseModel.class))
                .collect(Collectors.toList());

        JLogFilterListResponseModel logFilterListResponseModel = new JLogFilterListResponseModel();
        logFilterListResponseModel.data = logFilterItemResponseModels;

        return new ServiceResponseModal(true, logFilterListResponseModel, null, "");

    }

    /**
     *
     * @param logFilterRequestModel
     * @return
     */
    public ServiceResponseModal getLogFilter(JLogFilterRequestModel logFilterRequestModel) {

        try {
            LogFilter logFilter = logFilterRepository.findByIdAndIsActive(logFilterRequestModel.id, 1);
            if (logFilter == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_ID.getCode()), ErrorCode.LOG_FILTER_INVALID_ID.getMessage());
            }
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JLogFilterResponseModel logFilterResponseModel = objectMapper.convertValue(logFilter, JLogFilterResponseModel.class);

            return new ServiceResponseModal(true, logFilterResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

    /**
     * Save the log filter
     * @param logFilterCreateRequestModel
     * @return
     */
    public ServiceResponseModal saveLogFilter(JLogFilterCreateRequestModel logFilterCreateRequestModel) {

        try {

            if (logFilterCreateRequestModel.filterTypeCode == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_FILTER_TYPE_CODE_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_FILTER_TYPE_CODE_IS_REQUIRED.getMessage());
            }

            FilterType filterType = filterTypeRepository.findByCode(logFilterCreateRequestModel.filterTypeCode);
            if (filterType == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_FILTER_TYPE_CODE.getCode()), ErrorCode.LOG_FILTER_INVALID_FILTER_TYPE_CODE.getMessage());
            }

            //TODO check the other parameters accordingly to the filter type

            LogFilter logFilter = new LogFilter();
            logFilter.setLogKey(logFilterCreateRequestModel.logKey);
            logFilter.setLogValue(logFilterCreateRequestModel.logValue);
            logFilter.setFilterType(filterType);
            logFilter.setIsActive(1);
            logFilter.setCreatedAt(new Date());
            logFilter.setUpdatedAt(new Date());

            logFilterRepository.save(logFilter);
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JLogFilterResponseModel logFilterResponseModel = objectMapper.convertValue(logFilter, JLogFilterResponseModel.class);

            return new ServiceResponseModal(true, logFilterResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

}
