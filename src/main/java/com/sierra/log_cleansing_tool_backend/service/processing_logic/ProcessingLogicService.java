package com.sierra.log_cleansing_tool_backend.service.processing_logic;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.log_filter.JLogFilterResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic.JProcessingLogicItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic.JProcessingLogicListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic.JProcessingLogicResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.*;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.*;
import com.sierra.log_cleansing_tool_backend.utility.error_handler.ErrorCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProcessingLogicService<T> implements IProcessingLogicService {

    @Autowired
    ProcessingLogicRepository processingLogicRepository;

    @Autowired
    Environment env;

    @Autowired
    private ExecutionRepository executionRepository;
    @Autowired
    private ProcessingLogicSymbolRepository processingLogicSymbolRepository;
    @Autowired
    private ProcessingTypeRepository processingTypeRepository;
    @Autowired
    private DuplicateRemovalRepository duplicateRemovalRepository;
    @Autowired
    private LogFilterRepository logFilterRepository;

    /**
     *
     * @return
     */
    public ServiceResponseModal getProcessingLogics() {

        Sort sort = Sort.by(Sort.Direction.ASC, "id");
        List<ProcessingLogic> processingLogics = processingLogicRepository.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JProcessingLogicItemResponseModel> processingLogicItemResponseModels = processingLogics.stream()
                .map(a -> objectMapper.convertValue(a, JProcessingLogicItemResponseModel.class))
                .collect(Collectors.toList());

        JProcessingLogicListResponseModel processingLogicListResponseModel = new JProcessingLogicListResponseModel();
        processingLogicListResponseModel.data = processingLogicItemResponseModels;

        return new ServiceResponseModal(true, processingLogicListResponseModel, null, "");

    }

    public ServiceResponseModal getProcessingLogic(JProcessingLogicRequestModel processingLogicRequestModel) {

        try {
            ProcessingLogic processingLogic = processingLogicRepository.findByIdAndIsActive(processingLogicRequestModel.id, 1);
            if (processingLogic == null) {
                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.PROCESSING_LOGIC_INVALID_ID.getCode()), ErrorCode.PROCESSING_LOGIC_INVALID_ID.getMessage());
            }
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            JProcessingLogicResponseModel processingLogicResponseModel = objectMapper.convertValue(processingLogic, JProcessingLogicResponseModel.class);

            return new ServiceResponseModal(true, processingLogicResponseModel, null, "");

        } catch (Exception e) {
            e.fillInStackTrace();
            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
        }
    }

//    /**
//     * Save the Processing Logic
//     * @param processingLogicCreateRequestModel
//     * @return
//     */
//    public ServiceResponseModal saveProcessingLogic(JProcessingLogicCreateRequestModel processingLogicCreateRequestModel) {
//
//        try {
//
//            if (processingLogicCreateRequestModel.executionName == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.PROCESSING_LOGIC_EXECUTION_NAME_IS_REQUIRED.getCode()), ErrorCode.PROCESSING_LOGIC_EXECUTION_NAME_IS_REQUIRED.getMessage());
//            }
//
//            Execution execution = executionRepository.findById(processingLogicCreateRequestModel.executionName);
//            if (filterType == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_FILTER_TYPE_CODE.getCode()), ErrorCode.LOG_FILTER_INVALID_FILTER_TYPE_CODE.getMessage());
//            }
//
//            if (logFilterCreateRequestModel.logKey == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_LOG_KEY_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_LOG_KEY_IS_REQUIRED.getMessage());
//            }
//
//            //TODO check the other parameters accordingly to the filter type
//
//            if(filterType.getCode().equals("KEY_VALUE_FILTER")){
//                //check logValue
//                if (logFilterCreateRequestModel.logValue == null) {
//                    return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_LOG_VALUE_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_LOG_VALUE_IS_REQUIRED.getMessage());
//                }
//            }
//
//            if (logFilterCreateRequestModel.exactLikeCode == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_EXACT_LIKE_CODE_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_EXACT_LIKE_CODE_IS_REQUIRED.getMessage());
//            }
//
//            ExactLike exactLike = exactLikeRepository.findByCode(logFilterCreateRequestModel.exactLikeCode);
//            //System.out.println("ExactLike: " + exactLike);
//            if (exactLike == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_EXACT_LIKE_CODE.getCode()), ErrorCode.LOG_FILTER_INVALID_EXACT_LIKE_CODE.getMessage());
//            }
//
//            if (logFilterCreateRequestModel.includeExcludeCode == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INCLUDE_EXCLUDE_CODE_IS_REQUIRED.getCode()), ErrorCode.LOG_FILTER_INCLUDE_EXCLUDE_CODE_IS_REQUIRED.getMessage());
//            }
//
//            IncludeExclude includeExclude = includeExcludeRepository.findByCode(logFilterCreateRequestModel.includeExcludeCode);
//            if (includeExclude == null) {
//                return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.LOG_FILTER_INVALID_INCLUDE_EXCLUDE_CODE.getCode()), ErrorCode.LOG_FILTER_INVALID_INCLUDE_EXCLUDE_CODE.getMessage());
//            }
//
//            ProcessingLogic processingLogic = new ProcessingLogic();
//            processingLogic.setExecution(execution);
//            processingLogic.setLogFilter(logFilter);
//            processingLogic.setProcessingLogicSymbol(processingLogicSymbol);
//            processingLogic.setDuplicateRemoval(duplicateRemoval);
//            processingLogic.setProcessingType(processingType);
//
//            logFilterRepository.save(logFilter);
//            ObjectMapper objectMapper = new ObjectMapper();
//            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//            objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
//            JLogFilterResponseModel logFilterResponseModel = objectMapper.convertValue(logFilter, JLogFilterResponseModel.class);
//
//            return new ServiceResponseModal(true, logFilterResponseModel, null, "");
//
//        } catch (Exception e) {
//            e.fillInStackTrace();
//            return new ServiceResponseModal<>(false, null, String.valueOf(ErrorCode.UNIDENTIFIED_EXCEPTION.getCode()), ErrorCode.UNIDENTIFIED_EXCEPTION.getMessage());
//        }
//
////        Execution execution = executionRepository.findById(1);
////        LogFilter logFilter = logFilterRepository.findByIdAndIsActive(1,1);
////        ProcessingLogicSymbol processingLogicSymbol = processingLogicSymbolRepository.findByCode("AND");
////        DuplicateRemoval duplicateRemoval = duplicateRemovalRepository.findByCountKey("SampleDR1");
////        ProcessingType processingType = processingTypeRepository.findByCode("FILTER");
////
////
////        ProcessingLogic processingLogic = new ProcessingLogic();
////        processingLogic.setExecution(execution);
////        processingLogic.setLogFilter(logFilter);
////        processingLogic.setProcessingLogicSymbol(processingLogicSymbol);
////        processingLogic.setDuplicateRemoval(duplicateRemoval);
////        processingLogic.setProcessingType(processingType);
////
////        processingLogicRepository.save(processingLogic);
////        ObjectMapper objectMapper = new ObjectMapper();
////        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
////        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
////        JProcessingLogicResponseModel processingLogicResponseModel = objectMapper.convertValue(processingLogic, JProcessingLogicResponseModel.class);
////
////        return new ServiceResponseModal(true, processingLogicResponseModel, null, "");
//
//    }
}
