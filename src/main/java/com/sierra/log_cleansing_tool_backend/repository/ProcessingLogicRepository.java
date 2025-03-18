package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.ProcessingLogic;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProcessingLogicRepository extends JpaRepository<ProcessingLogic, Integer> {

    List<ProcessingLogic> getProcessingLogicById(int id, Sort sort);

    ProcessingLogic findById(int id);

    ProcessingLogic findByIdAndIsActive(int id, int isActive);

    @Query("SELECT pl FROM ProcessingLogic pl " +
            " LEFT JOIN pl.execution ex " +
            " WHERE pl.isActive = :isActive " +
            " AND ex.id = :id ")
    List<ProcessingLogic> findByExecutionIdAndIsActiveOrdered(@Param("id") int id, @Param("isActive") int isActive, Sort sort);

    List<ProcessingLogic> findByExecutionIdAndIsActive(int id, int isActive, Sort sort);

    //List<ProcessingLogic> findByExecutionLogicIdAndIsActive(int id, int isActive, Sort sort);

}