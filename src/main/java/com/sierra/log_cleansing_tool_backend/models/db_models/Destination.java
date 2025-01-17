package com.sierra.log_cleansing_tool_backend.models.db_models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.lang.NonNull;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Entity
@Table(name = "destination")
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "execution_logic")
    private ExecutionLogic executionLogic;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "source")
    private Source source;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "duplicate_removal")
    private DuplicateRemoval duplicateRemoval;

    @NonNull
    @Column(name = "name")
    private String name;

    @NonNull
    @Column(name = "unique_file_name") //TODO make unique
    private String uniqueFileName;

    @NonNull
    @Column(name = "is_active")
    private Integer isActive;

    @NonNull
    @Column(name = "created_at")
    private Date createdAt;

    @NonNull
    @Column(name = "created_by")
    private String createdBy; //TODO User Relation

    @NonNull
    @Column(name = "updated_at")
    private Date updatedAt;

    @NonNull
    @Column(name = "updated_by")
    private String updatedBy; //TODO User Relation
}
