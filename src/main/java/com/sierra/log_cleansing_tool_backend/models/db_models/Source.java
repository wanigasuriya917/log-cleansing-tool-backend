package com.sierra.log_cleansing_tool_backend.models.db_models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.joda.time.DateTime;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Entity
@Table(name = "source")
public class Source {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

    @NonNull
    @Column(name = "name")
    private String name;

    @NonNull
    @Column(name = "unique_identifier")
    private String uniqueIdentifier;

    @NonNull
    @Column(name = "is_active")
    private Integer isActive = 1;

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

    @NonNull
    @Column(name = "log_delimiter")
    private String logDelimiter;

    @NonNull
    @Column(name = "string_delimiter")
    private String stringDelimiter;

    @NonNull
    @Column(name = "elastic_search_index")
    private String elasticSearchIndex;

}