package com.sierra.log_cleansing_tool_backend.service.destination;

import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.destination.JDestinationRequestModel;
import com.sierra.log_cleansing_tool_backend.models.api_request_models.log_filter.JLogFilterCreateRequestModel;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface IDestinationService {

    ServiceResponseModal getDestinations();

    ServiceResponseModal getDestination(JDestinationRequestModel destinationRequestModel);

    ServiceResponseModal saveDestination(JDestinationCreateRequestModel destinationCreateRequestModel);

    ServiceResponseModal getExecutionLogicsForSource(int sourceId, int isActive);

}
