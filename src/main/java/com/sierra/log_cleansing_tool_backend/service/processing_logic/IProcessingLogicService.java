package com.sierra.log_cleansing_tool_backend.service.processing_logic;

import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.processing_logic.JProcessingLogicRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface IProcessingLogicService {

    ServiceResponseModal getProcessingLogics();

    ServiceResponseModal getProcessingLogic(JProcessingLogicRequestModel processingLogicRequestModel);

//    ServiceResponseModal saveProcessingLogic(JProcessingLogicCreateRequestModel processingLogicCreateRequestModel);


}
