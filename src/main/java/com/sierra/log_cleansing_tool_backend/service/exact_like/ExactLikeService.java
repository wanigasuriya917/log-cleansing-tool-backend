package com.sierra.log_cleansing_tool_backend.service.exact_like;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.exact_like.JExactLikeListResponseModel;
import com.sierra.log_cleansing_tool_backend.models.api_response_models.exact_like.JExactLikeResponseModel;
import com.sierra.log_cleansing_tool_backend.models.db_models.ExactLike;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.ExactLikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExactLikeService<T> implements IExactLikeService {
    @Autowired
    ExactLikeRepository exactLikeRepository;

    @Autowired
    Environment env;

    public ServiceResponseModal getExactLikes() {

        List<ExactLike> exactLikes = exactLikeRepository.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        List<JExactLikeResponseModel> logFilterItemResponseModels = exactLikes.stream()
                .map(a -> objectMapper.convertValue(a, JExactLikeResponseModel.class))
                .collect(Collectors.toList());

        JExactLikeListResponseModel exactLikeListResponseModel = new JExactLikeListResponseModel();
        exactLikeListResponseModel.data = logFilterItemResponseModels;

        return new ServiceResponseModal(true, exactLikeListResponseModel, null, "");

    }
}