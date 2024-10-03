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
@Table(name = "processing_logic")
public class ProcessingLogic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "execution")
    private Execution execution;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "processing_logic_symbol")
    private ProcessingLogicSymbol processingLogicSymbol;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "processing_type")
    private ProcessingType processingType;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "duplicate_removal")
    private DuplicateRemoval duplicateRemoval;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "log_filter")
    private LogFilter logFilter;

}
