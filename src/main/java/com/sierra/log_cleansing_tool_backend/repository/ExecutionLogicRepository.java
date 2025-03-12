package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.ExecutionLogic;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExecutionLogicRepository extends JpaRepository<ExecutionLogic, Integer> {

    List<ExecutionLogic> getExecutionLogicByIsActive(int isActive, Sort sort);

    ExecutionLogic findByIdAndIsActive(int id, int isActive);

    ExecutionLogic findByNameAndIsActive(String name, int isActive);

}
