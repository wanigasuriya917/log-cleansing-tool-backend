package com.sierra.log_cleansing_tool_backend.service.source;

import com.sierra.log_cleansing_tool_backend.models.api_request_models.source.JSourceCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.source.JSourceRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface ISourceService {
    ServiceResponseModal getSources();

    ServiceResponseModal getSourceById(JSourceRequestModel sourceRequestModel);

    ServiceResponseModal saveSource(JSourceCreateRequestModel sourceCreateRequestModel);

}
