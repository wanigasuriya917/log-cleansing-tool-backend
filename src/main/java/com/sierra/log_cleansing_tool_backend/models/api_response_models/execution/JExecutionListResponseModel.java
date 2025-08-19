package com.sierra.log_cleansing_tool_backend.models.api_response_models.execution;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class JExecutionListResponseModel {

    @JsonProperty("data")
    public List<JExecutionListItemResponseModel> data;

    @JsonProperty("totalRecords")
    public long totalRecords;

    @JsonProperty("pageable")
    public Pageable pageable;

}