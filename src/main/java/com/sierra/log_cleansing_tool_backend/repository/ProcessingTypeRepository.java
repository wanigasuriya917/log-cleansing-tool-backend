package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.DuplicateRemoval;
import com.sierra.log_cleansing_tool_backend.models.db_models.ProcessingType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessingTypeRepository extends JpaRepository<ProcessingType, Integer> {

    ProcessingType findByCode(String code);


}
