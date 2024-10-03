package com.sierra.log_cleansing_tool_backend.service.processing_logic_symbol;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic_symbol.JProcessingLogicSymbolListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.processing_logic_symbol.JProcessingLogicSymbolResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.ProcessingLogicSymbol;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.ProcessingLogicSymbolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProcessingLogicSymbolService<T> implements IProcessingLogicSymbolService {

    @Autowired
    ProcessingLogicSymbolRepository processingLogicSymbolRepository;

    @Autowired
    Environment env;
    public ServiceResponseModal getProcessingLogicSymbols() {

        List<ProcessingLogicSymbol> processingLogicSymbols = processingLogicSymbolRepository.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JProcessingLogicSymbolResponseModel> logFilterItemResponseModels = processingLogicSymbols.stream()
                .map(a -> objectMapper.convertValue(a, JProcessingLogicSymbolResponseModel.class))
                .collect(Collectors.toList());

        JProcessingLogicSymbolListResponseModel processingLogicSymbolListResponseModel = new JProcessingLogicSymbolListResponseModel();
        processingLogicSymbolListResponseModel.data = logFilterItemResponseModels;

        return new ServiceResponseModal(true, processingLogicSymbolListResponseModel, null, "");
    }

}