package com.sierra.log_cleansing_tool_backend.models.api_response_models.destination;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JDestinationListResponseModel {

    @JsonProperty("data")
    public List<JDestinationItemResponseModel> data;

}
