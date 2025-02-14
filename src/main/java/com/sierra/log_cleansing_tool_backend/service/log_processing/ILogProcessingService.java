package com.sierra.log_cleansing_tool_backend.service.log_processing;

import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import org.elasticsearch.action.search.SearchResponse;

public interface ILogProcessingService {

    ServiceResponseModal processLog(String elasticSearchIndex);
    ServiceResponseModal processAggregations(String elasticSearchIndex);

}
