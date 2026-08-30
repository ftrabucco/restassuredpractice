package com.franciscotrabucco.practice.api.model;

public record LoginRequest(
   String email,
   String password
) {}
