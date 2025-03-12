package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.Destination;
import com.sierra.log_cleansing_tool_backend.models.db_models.ExecutionLogic;
import com.sierra.log_cleansing_tool_backend.models.db_models.LogFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface DestinationRepository extends JpaRepository<Destination, Integer> {

    List<Destination> getDestinationByIsActive(int isActive, Sort sort);

    Destination findByIdAndIsActive(int id, int isActive);

    Destination findByName(String name);

    // Alternative method using derived query name
    //List<Destination> getExecutionLogicsForSource(int sourceId, int isActive);

    // Get only execution logic for a source
    @Query("SELECT DISTINCT d.executionLogic FROM Destination d " +
            "WHERE d.source.id = :sourceId AND d.isActive = :isActive")
    List<ExecutionLogic> getExecutionLogicsForSource(
            @Param("sourceId") Integer sourceId,
            @Param("isActive") int isActive
    );

}
