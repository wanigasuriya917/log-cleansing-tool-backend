package com.sierra.log_cleansing_tool_backend.service.source;

import com.sierra.log_cleansing_tool_backend.models.api_request_models.source.JSourceCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface ISourceService {
    ServiceResponseModal getSources();

    ServiceResponseModal saveSource(JSourceCreateRequestModel sourceCreateRequestModel);

}
