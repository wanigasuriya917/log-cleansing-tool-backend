package com.sierra.log_cleansing_tool_backend.service.log_processing;

import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface ILogProcessingUpperService {
    ServiceResponseModal processLogProcessings(String elasticSearchIndex, String startTime, String endTime);

}
