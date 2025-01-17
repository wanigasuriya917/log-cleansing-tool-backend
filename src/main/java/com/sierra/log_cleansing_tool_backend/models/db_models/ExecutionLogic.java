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
@Table(name = "execution_logic")
public class ExecutionLogic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

//    @NonNull
//    @ManyToOne
//    @JoinColumn(name = "processing_logic")
//    private ProcessingLogic processingLogic;

    @NonNull
    @Column(name = "name")
    private String name;

    @NonNull
    @Column(name = "is_active")
    private Integer isActive;

}