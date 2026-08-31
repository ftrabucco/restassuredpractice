package com.franciscotrabucco.practice.api.support.config;

public record TestConfig(
        String baseUrl,
        String userEmail,
        String userPassword
) {}