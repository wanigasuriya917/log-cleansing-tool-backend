package com.sierra.log_cleansing_tool_backend.models.db_models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.lang.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Entity
@Table(name = "duplicate_removal_exclude")
public class DuplicateRemovalExclude {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "duplicate_removal")
    private DuplicateRemoval duplicateRemoval;

    @NonNull
    @Column(name = "key_name")
    private String keyName;

    @NonNull
    @Column(name = "is_active")
    private Integer isActive = 1;

}