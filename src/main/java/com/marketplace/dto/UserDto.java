package com.marketplace.dto;

import com.marketplace.common.enums.UserRole;

import java.util.UUID;

public class UserDto {
    private UUID id;
    private String email;
    private String name;
    private UserRole role;

    // Constructors
    public UserDto() {}

    public UserDto(UUID id, String email, String name, UserRole role) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.role = role;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
}
