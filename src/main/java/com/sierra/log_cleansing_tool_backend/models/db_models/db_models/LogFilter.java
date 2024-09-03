package com.sierra.log_cleansing_tool_backend.models.db_models.db_models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.lang.NonNull;

import java.util.Date;
import java.util.Set;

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
    @Column(name = "log_key")
    private String log_key;

    @NonNull
    @Column(name = "log_value")
    private String log_value;

    @Column(name = "is_active")
    private int isActive = 1;

    @NonNull
    @Column(name = "created_at")
    private Date createdAt;

    @NonNull
    @Column(name = "updated_at")
    private Date updatedAt;
}
