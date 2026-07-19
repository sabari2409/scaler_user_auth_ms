package com.scaler.auth.models.assignment_1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "users_")
public class UserModelAssignment1 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private String password;

    private String email;

    private Boolean enabled;

    private Boolean tokenExpired;

//    @ManyToOne
//    @JoinColumn(name = "role_id")
//    private RoleAssignment1 role;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "users_roles_",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @Fetch(FetchMode.SUBSELECT)
    private List<RoleAssignment1> roles;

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
