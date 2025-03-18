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

//    @NonNull
//    @ManyToOne
//    @JoinColumn(name = "execution_logic")
//    private ExecutionLogic executionLogic;

    @Nullable
    @ManyToOne
    @JoinColumn(name = "execution")
    private Execution execution;

    @Nullable
    @ManyToOne
    @JoinColumn(name = "log_filter")
    private LogFilter logFilter;

    @Nullable
    @ManyToOne
    @JoinColumn(name = "processing_logic_symbol")
    private ProcessingLogicSymbol processingLogicSymbol;

    @Nullable
    @ManyToOne
    @JoinColumn(name = "processing_type")
    private ProcessingType processingType;

    @NonNull
    @Column(name = "order_number")
    private Integer orderNumber;

    @NonNull
    @Column(name = "is_active")
    private Integer isActive = 1;

    @Nullable
    @Column(name = "created_at")
    private Date createdAt;

    @Nullable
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
