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
@Table(name = "processing_logic")
public class ProcessingLogic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

    @NonNull
    @Column(name = "order_number")
    private Integer orderNumber;

    @Nullable
    @ManyToOne
    @JoinColumn(name = "execution")
    private Execution execution;

    @Nullable
    @ManyToOne
    @JoinColumn(name = "processing_logic_symbol")
    private ProcessingLogicSymbol processingLogicSymbol;

    @Nullable
    @ManyToOne
    @JoinColumn(name = "processing_type")
    private ProcessingType processingType;

//    @Nullable
//    @ManyToOne
//    @JoinColumn(name = "duplicate_removal")
//    private DuplicateRemoval duplicateRemoval;

    @Nullable
    @ManyToOne
    @JoinColumn(name = "log_filter")
    private LogFilter logFilter;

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

    //TODO new entity for dup
    //TODO new entity for key_replcae

}
