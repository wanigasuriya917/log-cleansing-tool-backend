package com.sierra.log_cleansing_tool_backend.service.processing_logic;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic.JProcessingLogicItemResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic.JProcessingLogicListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.ProcessingLogic;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.*;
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
}
