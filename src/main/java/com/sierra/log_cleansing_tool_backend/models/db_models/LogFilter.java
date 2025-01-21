package com.sierra.log_cleansing_tool_backend.models.db_models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Entity
@Table(name = "log_filter")
public class LogFilter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "filter_type")
    private FilterType filterType;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "exact_like")
    private ExactLike exactLike;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "include_exclude")
    private IncludeExclude includeExclude;

    @NonNull
    @Column(name = "log_key")
    private String logKey;

    @NonNull
    @Column(name = "log_value")
    private String logValue;

    @Column(name = "is_active")
    private int isActive = 1;

    @NonNull
    @Column(name = "created_at")
    private Date createdAt;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;

    @Nullable
    @Column(name = "updated_at")
    private Date updatedAt;

    @Nullable
    @ManyToOne
    @JoinColumn(name = "updated_by")
    private User updatedBy;

}
