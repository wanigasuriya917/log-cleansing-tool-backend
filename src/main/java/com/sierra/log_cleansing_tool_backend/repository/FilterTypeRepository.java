package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.FilterType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilterTypeRepository extends JpaRepository<FilterType, Integer> {

    FilterType findByCode(String code);

}
