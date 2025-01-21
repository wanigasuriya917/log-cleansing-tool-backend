package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.LogFilter;
import com.sierra.log_cleansing_tool_backend.models.db_models.ProcessingLogic;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProcessingLogicRepository extends JpaRepository<ProcessingLogic, Integer> {

    List<ProcessingLogic> getProcessingLogicById(int id, Sort sort);

    ProcessingLogic findById(int id);

    ProcessingLogic findByIdAndIsActive(int id, int isActive);

}