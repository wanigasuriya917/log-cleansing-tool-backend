package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.KeyReplace;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KeyReplaceRepository extends JpaRepository<KeyReplace, Integer> {

    List<KeyReplace> getKeyReplaceByIsActive(int isActive, Sort sort);

    KeyReplace findByKeyNameAndIsActive(String keyName, int isActive);

}
