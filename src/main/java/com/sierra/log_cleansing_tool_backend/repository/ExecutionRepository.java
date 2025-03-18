package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.Execution;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExecutionRepository extends JpaRepository<Execution, Integer> {
    Execution findByNameAndIsActive(String name, int isActive);
    Execution findByIdAndIsActive(int id, int isActive);
    Execution findById(int id);
}