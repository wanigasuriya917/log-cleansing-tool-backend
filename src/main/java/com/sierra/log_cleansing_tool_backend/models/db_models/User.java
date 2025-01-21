package com.sierra.log_cleansing_tool_backend.models.db_models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import javax.validation.constraints.Email;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Entity
@Table(name = "user")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

    @Column(name = "uuid", unique = true, nullable = false)
    private String uuid;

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

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getUsername() {
        return this.email;
    }

}