package com.sierra.log_cleansing_tool_backend.service.log_processing;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;
import com.sierra.log_cleansing_tool_backend.repository.DestinationRepository;
import com.sierra.log_cleansing_tool_backend.service.destination.DestinationService;
import com.sierra.log_cleansing_tool_backend.service.processing_logic.ProcessingLogicService;
import com.sierra.log_cleansing_tool_backend.service.source.ISourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogProcessingUpperService<T> implements ILogProcessingUpperService {
    @Autowired
    ISourceService sourceService;
    @Autowired
    private DestinationRepository destinationRepository;
    @Autowired
    private DestinationService destinationService;
    @Autowired
    private ProcessingLogicService processingLogicService;
    @Autowired
    private LogProcessingService logProcessingService;

    @Override
    public ServiceResponseModal processLogProcessings(String elasticSearchIndex, String startTime, String endTime) {
        ServiceResponseModal source = sourceService.getSources();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

        JsonNode rootNode = objectMapper.valueToTree(source.getContent());
        JsonNode dataArray = rootNode.get("data");

        if (dataArray != null && dataArray.isArray() && dataArray.size() > 0) {
            JsonNode firstSource = dataArray.get(0);
            int sourceId = firstSource.has("id") ? firstSource.get("id").asInt() : 0;
            System.out.println("----Data array----" + dataArray);

            if (sourceId > 0) {
                ServiceResponseModal destination = destinationService.getDestinations();
                JsonNode destinationRoot = objectMapper.valueToTree(destination.getContent());
                JsonNode destinationDataArray = destinationRoot.get("data");

                System.out.println("----Destination Data Array----" + destinationDataArray);

                if (destinationDataArray != null && destinationDataArray.isArray() && destinationDataArray.size() > 0) {
                    JsonNode firstDestination = destinationDataArray.get(0);

                    int destinationId = firstDestination.has("id") ? firstDestination.get("id").asInt() : 0;
                    String uniqueFileNameInDestination = firstDestination.has("uniqueFileName")
                            ? firstDestination.get("uniqueFileName").asText()
                            : "";

                    System.out.println("----Destination Id----" + destinationId);
                    System.out.println("----Unique File Name----" + uniqueFileNameInDestination);
                    ServiceResponseModal response = logProcessingService.processAggregations(elasticSearchIndex, uniqueFileNameInDestination, startTime, endTime);

                    //return new ServiceResponseModal(true, response, null, "");
                    return response;
                } else {
                    System.out.println("No destination data found.");
                }
            }
        }
        return null;
    }
}
