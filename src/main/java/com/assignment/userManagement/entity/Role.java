package com.assignment.userManagement.entity;

import jakarta.persistence.*;
@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String roleName;

    // Getters and setters

    public Long getId() {
        return id;
    }

    public String getRoleName() {
        return roleName;
    }
}