package com.sierra.log_cleansing_tool_backend.models.db_models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import org.springframework.lang.NonNull;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

    @Email
    @Column(name = "email", nullable = false)
    private String email;

    @NonNull
    @Column(name = "password")
    private String password; // Ensure this is hashed before saving


    @Column(name = "is_active")
    private int isActive = 1;

    @NonNull
    @Column(name = "created_at")
    private Date createdAt;

    @NonNull
    @Column(name = "updated_at")
    private Date updatedAt;


}