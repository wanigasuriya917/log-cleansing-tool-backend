package com.sierra.log_cleansing_tool_backend.service.processing_type;

import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_type.JProcessingTypeRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface IProcessingTypeService {

    ServiceResponseModal getProcessingTypes();
    ServiceResponseModal getProcessingTypeByCode(JProcessingTypeRequestModel processingTypeRequestModel);

}
