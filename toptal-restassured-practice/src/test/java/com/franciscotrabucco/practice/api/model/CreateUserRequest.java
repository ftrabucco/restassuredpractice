package com.franciscotrabucco.practice.api.model;

public record CreateUserRequest(
        String name,
        String email,
        String role
){};
