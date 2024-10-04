package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.IncludeExclude;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncludeExcludeRepository extends JpaRepository<IncludeExclude, Integer> {
    IncludeExclude findByCode(String code);
}
