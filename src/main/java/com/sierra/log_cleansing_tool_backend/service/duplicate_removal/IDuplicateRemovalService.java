package com.sierra.log_cleansing_tool_backend.service.duplicate_removal;

import com.sierra.log_cleansing_tool_backend.models.util.ServiceResponseModal;

public interface IDuplicateRemovalService {
    ServiceResponseModal getDuplicateRemovals();
}
