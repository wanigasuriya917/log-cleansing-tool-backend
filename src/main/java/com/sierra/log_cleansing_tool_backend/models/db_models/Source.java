package com.sierra.log_cleansing_tool_backend.models.db_models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.joda.time.DateTime;
import org.springframework.lang.NonNull;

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
    private Integer isActive;

    @NonNull
    @Column(name = "created_at")
    private DateTime createdAt;

    @NonNull
    @Column(name = "created_by")
    private String createdBy; //TODO User Relation

    @NonNull
    @Column(name = "updated_at")
    private DateTime updatedAt;

    @NonNull
    @Column(name = "updated_by")
    private String updatedBy; //TODO User Relation

    //add paameters
    @NonNull
    @Column(name = "log_delimiter")
    private String logDelimiter;

    @NonNull
    @Column(name = "key_value_delimiter")
    private String keyValueDelimiter;

}