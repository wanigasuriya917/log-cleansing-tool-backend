package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.ProcessingLogicSymbol;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessingLogicSymbolRepository extends JpaRepository<ProcessingLogicSymbol, Integer> {

    ProcessingLogicSymbol findByCode(String code);

}
