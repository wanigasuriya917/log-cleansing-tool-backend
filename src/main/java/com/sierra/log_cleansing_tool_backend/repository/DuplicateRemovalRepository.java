package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.DuplicateRemoval;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DuplicateRemovalRepository extends JpaRepository<DuplicateRemoval, Integer> {

    DuplicateRemoval findByCountSendIndex(String countSendIndex);
    DuplicateRemoval findById(int id);
}