package com.sierra.log_cleansing_tool_backend.service.key_replace;

import com.sierra.log_cleansing_tool_backend.models.api_request_models.key_replace.JKeyReplaceCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.key_replace.JKeyReplaceRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface IKeyReplaceService {

    ServiceResponseModal getKeyReplaces();

    ServiceResponseModal getKeyReplace(JKeyReplaceRequestModel keyReplaceRequestModel);

    ServiceResponseModal saveKeyReplace(JKeyReplaceCreateRequestModel keyReplaceCreateRequestModel);

}