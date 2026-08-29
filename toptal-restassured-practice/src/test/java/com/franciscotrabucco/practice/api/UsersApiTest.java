package com.franciscotrabucco.practice.api;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;

class UsersApiTest {
    private static FakeUsersApi api;
    private static UserApiClient usersClient;

    @BeforeAll
    static void startApi() throws Exception {
        api = FakeUsersApi.start();
        usersClient = new UserApiClient(api.baseUrl());
    }

    @AfterAll
    static void stopApi() {
        api.stop();
    }

    @Test
    void shouldGetUserById() {
        usersClient.getUserById(1)
                .statusCode(200)
                .contentType("application/json")
                .body("id", equalTo(1))
                .body("name", equalTo("Francisco"))
                .body("email", equalTo("francisco@example.com"))
                .body("role", equalTo("QA_AUTOMATION"));
    }

    @Test
    void shouldReturn404ForNonExistentUser() {
        usersClient.getUserById(999)
                .statusCode(404)
                .contentType("application/json")
                .body("error", equalTo("user_not_found"));
    }

    @Test
    void shouldCreateUser(){
        String payload = """
                {
                  "name": "New User",
                  "email": "new.user@example.com",
                  "role": "QA_AUTOMATION"
                }
                """;

        usersClient.createUser(payload)
                .statusCode(201)
                .contentType("application/json")
                .body("id", equalTo(2))
                .body("name", equalTo("New User"))
                .body("email", equalTo("new.user@example.com"))
                .body("role", equalTo("QA_AUTOMATION"));
    }

    @Test
    void shouldReturn400ForInvalidPayload(){
        String payload = """
                {
                  "name": "Invalid User",
                  "email": "invalid-email",
                  "role": "QA_AUTOMATION"
                }
                """;
        usersClient.createUser(payload)
                .statusCode(400)
                .contentType("application/json")
                .body("error", equalTo("invalid_email"));
    }
}
