package com.sierra.log_cleansing_tool_backend.service.duplicate_removal;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.duplicate_removal.JDuplicateRemovalListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.duplicate_removal.JDuplicateRemovalResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.DuplicateRemoval;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.DuplicateRemovalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DuplicateRemovalService<T> implements IDuplicateRemovalService {
    @Autowired
    DuplicateRemovalRepository duplicateRemovalRepository;

    @Autowired
    Environment env;

    public ServiceResponseModal getDuplicateRemovals() {

        List<DuplicateRemoval> duplicateRemovals = duplicateRemovalRepository.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JDuplicateRemovalResponseModel> logFilterItemResponseModels = duplicateRemovals.stream()
                .map(a -> objectMapper.convertValue(a, JDuplicateRemovalResponseModel.class))
                .collect(Collectors.toList());

        JDuplicateRemovalListResponseModel duplicateRemovalListResponseModel = new JDuplicateRemovalListResponseModel();
        duplicateRemovalListResponseModel.data = logFilterItemResponseModels;

        return new ServiceResponseModal(true, duplicateRemovalListResponseModel, null, "");
    }
}
