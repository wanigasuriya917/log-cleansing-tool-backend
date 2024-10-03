package com.sierra.log_cleansing_tool_backend.service.processing_type;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_type.JProcessingTypeListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_type.JProcessingTypeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.ProcessingType;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.ProcessingTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProcessingTypeService<T> implements IProcessingTypeService {

    @Autowired
    ProcessingTypeRepository processingTypeRepository;

    @Autowired
    Environment env;
    public ServiceResponseModal getProcessingTypes() {
        List<ProcessingType> processingTypes = processingTypeRepository.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JProcessingTypeResponseModel> logFilterItemResponseModels = processingTypes.stream()
                .map(a -> objectMapper.convertValue(a, JProcessingTypeResponseModel.class))
                .collect(Collectors.toList());

        JProcessingTypeListResponseModel processingTypeListResponseModel = new JProcessingTypeListResponseModel();
        processingTypeListResponseModel.data = logFilterItemResponseModels;

        return new ServiceResponseModal(true, processingTypeListResponseModel, null, "");
    }
}
