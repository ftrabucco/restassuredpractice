package com.franciscotrabucco.practice.api.model;

public record UserResponse(
            int id,
            String name,
            String email,
            String role
) {};

