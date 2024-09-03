package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.db_models.LogFilter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogFilterRepository extends JpaRepository<LogFilter, Integer> {

}
