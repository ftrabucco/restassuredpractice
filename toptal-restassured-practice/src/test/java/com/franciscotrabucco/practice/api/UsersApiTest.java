package com.franciscotrabucco.practice.api;

import com.franciscotrabucco.practice.api.model.CreateUserRequest;
import com.franciscotrabucco.practice.api.model.UserResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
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
        Response response = usersClient.getUserById(1);
        response.then()
            .statusCode(200)
            .contentType("application/json");

        UserResponse userResponse = response.as(UserResponse.class);
        assertThat(userResponse.id()).isEqualTo(1);
        assertThat(userResponse.name()).isEqualTo("Francisco");
        assertThat(userResponse.email()).isEqualTo("francisco@example.com");
        assertThat(userResponse.role()).isEqualTo("QA_AUTOMATION");
    }

    @Test
    void shouldReturn404ForNonExistentUser() {
        given()
                .baseUri(api.baseUrl())
        .when()
                .get("/users/999")
        .then()
                .statusCode(404)
                .contentType("application/json")
                .body("error", equalTo("user_not_found"));
    }

    @Test
    void shouldCreateUser(){
        CreateUserRequest request = new CreateUserRequest(
                "someName", "mail@some", "CloudDev");

        Response response = usersClient.createUser(request);
        response.then().statusCode(201).contentType("application/json");
        UserResponse userResponse = response.as(UserResponse.class);

        assertThat(userResponse.id()).isEqualTo(2);
        assertThat(userResponse.name()).isEqualTo("New User");
        assertThat(userResponse.email()).isEqualTo("new.user@example.com");
        assertThat(userResponse.role()).isEqualTo("QA_AUTOMATION");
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
        given()
            .baseUri(api.baseUrl())
            .contentType("application/json")
            .body(payload)
        .when()
            .post("/users")
        .then()
            .statusCode(400)
            .contentType("application/json")
            .body("error", equalTo("invalid_email"));
    }
}
