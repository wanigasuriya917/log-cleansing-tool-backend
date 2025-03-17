package com.sierra.log_cleansing_tool_backend.service.log_filter;

import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterDeleteRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterUpdateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.*;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.*;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.service.user.IUserService;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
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

    @Autowired
    private ExactLikeRepository exactLikeRepository;

    @Autowired
    private IncludeExcludeRepository includeExcludeRepository;
    @Autowired
    private IUserService userService;

    /**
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
            JLogFilterItemResponseModel logFilterItemResponseModel = objectMapper.convertValue(logFilter, JLogFilterItemResponseModel.class);

            return new ServiceResponseModal(true, logFilterItemResponseModel, null, "");
        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

    /**
     * @param logFilterRequestModel
     * @return
     */
    public ServiceResponseModal getLogFilterString(JLogFilterRequestModel logFilterRequestModel) {
        try {
            LogFilter logFilter = logFilterRepository.findByLogStringAndIsActive(logFilterRequestModel.logString, 1);
            if (logFilter == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_LOG_STRING_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_LOG_STRING_IS_REQUIRED.getMessage());
            }
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JLogFilterItemResponseModel logFilterItemResponseModel = objectMapper.convertValue(logFilter, JLogFilterItemResponseModel.class);

            return new ServiceResponseModal(true, logFilterItemResponseModel, null, "");
        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

    /**
     * Save the log filter
     * parameters are validated according to the filterTypeCode
     *
     * @param logFilterCreateRequestModel
     * @return
     */
    public ServiceResponseModal saveLogFilter(JLogFilterCreateRequestModel logFilterCreateRequestModel) {

        try {

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_NOT_AUTHENTICATED.getCode()), ErrorCode.USER_NOT_AUTHENTICATED.getMessage());
            }

            // Get the currentUser through principal object
            Object principal = authentication.getPrincipal();
            User currentUser = userService.getUserByPrincipal(principal);
            //System.out.println("hhhhhhhhhhhh");

            if (currentUser == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_NOT_FOUND.getCode()), ErrorCode.USER_NOT_FOUND.getMessage());
            }

            if (logFilterCreateRequestModel.filterTypeCode == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_FILTER_TYPE_CODE_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_FILTER_TYPE_CODE_IS_REQUIRED.getMessage());
            }

            FilterType filterType = filterTypeRepository.findByCode(logFilterCreateRequestModel.filterTypeCode);
            if (filterType == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_FILTER_TYPE_CODE.getCode()), ErrorCode.LOG_FILTER_INVALID_FILTER_TYPE_CODE.getMessage());
            }

            if (logFilterCreateRequestModel.logString == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_LOG_STRING_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_LOG_STRING_IS_REQUIRED.getMessage());
            }

            if (logFilterCreateRequestModel.exactLikeCode == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_EXACT_LIKE_CODE_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_EXACT_LIKE_CODE_IS_REQUIRED.getMessage());
            }

            ExactLike exactLike = exactLikeRepository.findByCode(logFilterCreateRequestModel.exactLikeCode);
            //System.out.println("ExactLike: " + exactLike);
            if (exactLike == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_EXACT_LIKE_CODE.getCode()), ErrorCode.LOG_FILTER_INVALID_EXACT_LIKE_CODE.getMessage());
            }

            if (logFilterCreateRequestModel.includeExcludeCode == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INCLUDE_EXCLUDE_CODE_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_INCLUDE_EXCLUDE_CODE_IS_REQUIRED.getMessage());
            }

            IncludeExclude includeExclude = includeExcludeRepository.findByCode(logFilterCreateRequestModel.includeExcludeCode);
            if (includeExclude == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_INCLUDE_EXCLUDE_CODE.getCode()), ErrorCode.LOG_FILTER_INVALID_INCLUDE_EXCLUDE_CODE.getMessage());
            }

            LogFilter logFilter = new LogFilter();
            logFilter.setLogString(logFilterCreateRequestModel.logString);
            logFilter.setFilterType(filterType);//NN
            logFilter.setExactLike(exactLike);//NN
            logFilter.setIncludeExclude(includeExclude);//NN
            logFilter.setIsActive(1);
            logFilter.setCreatedAt(new Date());
            logFilter.setCreatedBy(currentUser);
            logFilter.setUpdatedAt(new Date());
            logFilter.setUpdatedBy(currentUser);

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


    /**
     * Update the log filter
     * parameters are validated according to the filterTypeCode
     *
     * @param logFilterUpdateRequestModel
     * @return
     */
    public ServiceResponseModal updateLogFilter(JLogFilterUpdateRequestModel logFilterUpdateRequestModel) {

        try {

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_NOT_AUTHENTICATED.getCode()), ErrorCode.USER_NOT_AUTHENTICATED.getMessage());
            }

            Object principal = authentication.getPrincipal();
            User currentUser = userService.getUserByPrincipal(principal);

            if (currentUser == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.USER_NOT_FOUND.getCode()), ErrorCode.USER_NOT_FOUND.getMessage());
            }

            if (logFilterUpdateRequestModel.id == 0) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_ID.getCode()), ErrorCode.LOG_FILTER_INVALID_ID.getMessage());
            }

            LogFilter logFilter = logFilterRepository.findByIdAndIsActive(logFilterUpdateRequestModel.id, 1);
            if (logFilter == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID.getCode()), ErrorCode.LOG_FILTER_INVALID.getMessage());
            }

            if (logFilterUpdateRequestModel.filterTypeCode == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_FILTER_TYPE_CODE_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_FILTER_TYPE_CODE_IS_REQUIRED.getMessage());
            }

            FilterType filterType = filterTypeRepository.findByCode(logFilterUpdateRequestModel.filterTypeCode);
            if (filterType == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_FILTER_TYPE_CODE.getCode()), ErrorCode.LOG_FILTER_INVALID_FILTER_TYPE_CODE.getMessage());
            }

            if (logFilterUpdateRequestModel.logString == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_LOG_STRING_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_LOG_STRING_IS_REQUIRED.getMessage());
            }

            if (logFilterUpdateRequestModel.exactLikeCode == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_EXACT_LIKE_CODE_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_EXACT_LIKE_CODE_IS_REQUIRED.getMessage());
            }

            ExactLike exactLike = exactLikeRepository.findByCode(logFilterUpdateRequestModel.exactLikeCode);
            if (exactLike == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_EXACT_LIKE_CODE.getCode()), ErrorCode.LOG_FILTER_INVALID_EXACT_LIKE_CODE.getMessage());
            }
            if (logFilterUpdateRequestModel.includeExcludeCode == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INCLUDE_EXCLUDE_CODE_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_INCLUDE_EXCLUDE_CODE_IS_REQUIRED.getMessage());
            }

            IncludeExclude includeExclude = includeExcludeRepository.findByCode(logFilterUpdateRequestModel.includeExcludeCode);
            if (includeExclude == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_INCLUDE_EXCLUDE_CODE.getCode()), ErrorCode.LOG_FILTER_INVALID_INCLUDE_EXCLUDE_CODE.getMessage());
            }

            logFilter.setLogString(logFilterUpdateRequestModel.logString);
            logFilter.setFilterType(filterType);
            logFilter.setExactLike(exactLike);
            logFilter.setIncludeExclude(includeExclude);
            logFilter.setIsActive(1);
            logFilter.setUpdatedAt(new Date());
            logFilter.setUpdatedBy(currentUser);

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

    public ServiceResponseModal deleteLogFilter(JLogFilterDeleteRequestModel logFilterDeleteRequestModel) {

        try {

            if (logFilterDeleteRequestModel.id == 0) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_ID.getCode()), ErrorCode.LOG_FILTER_INVALID_ID.getMessage());
            }

            LogFilter logFilter = logFilterRepository.findByIdAndIsActive(logFilterDeleteRequestModel.id, 1);
            //System.out.println("LDRM"+logFilterDeleteRequestModel);
            if (logFilter == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID.getCode()), ErrorCode.LOG_FILTER_INVALID.getMessage());
            }

            logFilter.setIsActive(0);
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
