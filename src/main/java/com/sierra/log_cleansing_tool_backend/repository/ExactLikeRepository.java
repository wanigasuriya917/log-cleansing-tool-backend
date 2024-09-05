package com.sierra.log_cleansing_tool_backend.repository;

import com.sierra.log_cleansing_tool_backend.models.db_models.ExactLike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExactLikeRepository extends JpaRepository<ExactLike, Integer> {
    ExactLike findByCode(String code);

}