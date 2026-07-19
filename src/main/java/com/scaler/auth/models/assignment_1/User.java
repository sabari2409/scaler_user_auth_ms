package com.scaler.auth.models.assignment_1;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Collection;

@Entity(name = "users_")
@Setter
@Getter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private boolean enabled;
    private boolean tokenExpired;

    @ManyToMany
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(
                    name = "user_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(
                    name = "role_id", referencedColumnName = "id"))
    @JsonManagedReference
    private Collection<Role> roles;
}

/**
 * Cardinality between user and roles
 * <p>
 * User            Roles (ADMIN, USER)
 * 1               1
 * M               1
 * <p>
 * Cardinality = Many to one
 * <p>
 * <p>
 * Cardinality between roles and privileges
 * <p>
 * Role        Privilege
 * 1               M
 * M               1
 * <p>
 * For example,
 * ROLE_ADMIN -> READ_USER, WRITE_USER, DELETE_USER, READ_REPORTS
 * ROLE_USER  -> READ_USER
 * <p>
 * Cardinality = Many to Many
 */
