package com.sierra.log_cleansing_tool_backend.service.log_filter;


import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterDeleteRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterUpdateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface ILogFilterService
{
    ServiceResponseModal getLogFilters();

    ServiceResponseModal getLogFilter(JLogFilterRequestModel logFilterRequestModel);
    ServiceResponseModal getLogFilterString(JLogFilterRequestModel logFilterRequestModel);

    ServiceResponseModal saveLogFilter(JLogFilterCreateRequestModel logFilterCreateRequestModel);

    ServiceResponseModal updateLogFilter(JLogFilterUpdateRequestModel logFilterUpdateRequestModel);
    ServiceResponseModal deleteLogFilter(JLogFilterDeleteRequestModel logFilterDeleteRequestModel);

}