package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.LogFilter;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LogFilterRepository extends JpaRepository<LogFilter, Integer> {

    List<LogFilter> getLogFilterByIsActive(int isActive, Sort sort);

    LogFilter findByIdAndIsActive(int id, int isActive);

    LogFilter findByLogStringAndIsActive(String logString, int isActive);

}
