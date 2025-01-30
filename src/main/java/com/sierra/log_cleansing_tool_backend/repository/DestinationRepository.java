package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.Destination;
import com.sierra.log_cleansing_tool_backend.models.db_models.LogFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface DestinationRepository extends JpaRepository<Destination, Integer> {

    List<Destination> getDestinationByIsActive(int isActive, Sort sort);

    Destination findByIdAndIsActive(int id, int isActive);

    Destination findByName(String name);

}
