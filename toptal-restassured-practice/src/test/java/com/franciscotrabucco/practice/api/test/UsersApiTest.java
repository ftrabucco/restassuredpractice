package com.franciscotrabucco.practice.api.test;

import com.franciscotrabucco.practice.api.client.UsersApiClient;
import com.franciscotrabucco.practice.api.model.CreateUserRequest;
import com.franciscotrabucco.practice.api.model.UserResponse;
import com.franciscotrabucco.practice.api.support.ApiClientFactory;
import com.franciscotrabucco.practice.api.support.FakeUsersApi;
import com.franciscotrabucco.practice.api.support.config.TestConfig;
import com.franciscotrabucco.practice.api.support.config.TestConfigLoader;
import com.franciscotrabucco.practice.api.support.factory.CreateUserRequests;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.equalTo;

class UsersApiTest {
    private static FakeUsersApi api;
    private static UsersApiClient usersClient;
    private static UsersApiClient invalidTokenUsersClient;
    private static UsersApiClient authenticatedUsersClient;

    @BeforeAll
    static void startApi() throws Exception {
        api = FakeUsersApi.start();

        TestConfig config = TestConfigLoader.fromEnvironment(
                api.baseUrl(),
                FakeUsersApi.VALID_EMAIL,
                FakeUsersApi.VALID_PASSWORD
        );
        ApiClientFactory clients = new ApiClientFactory(config);

        usersClient = clients.usersClient();
        invalidTokenUsersClient = clients.invalidTokenUsersClient();
        authenticatedUsersClient = clients.authenticatedUsersClient();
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
                .contentType(ContentType.JSON);

        UserResponse userResponse = response.as(UserResponse.class);
        assertThat(userResponse.id()).isEqualTo(1);
        assertThat(userResponse.name()).isEqualTo("Francisco");
        assertThat(userResponse.email()).isEqualTo("francisco@example.com");
        assertThat(userResponse.role()).isEqualTo("QA_AUTOMATION");
    }

    @Test
    void shouldReturn404ForNonExistentUser() {
        Response response = usersClient.getUserById(999);

        response.then()
                .statusCode(404)
                .contentType(ContentType.JSON)
                .body("error", equalTo("user_not_found"));
    }

    @Test
    void shouldCreateUser() {
        CreateUserRequest request = CreateUserRequests
                .validUser()
                .build();

        Response response = usersClient.createUser(request);

        response.then()
                .statusCode(201)
                .contentType(ContentType.JSON);

        UserResponse userResponse = response.as(UserResponse.class);
        assertThat(userResponse.id()).isEqualTo(2);
        assertThat(userResponse.name()).isEqualTo("New User");
        assertThat(userResponse.email()).isEqualTo("new.user@example.com");
        assertThat(userResponse.role()).isEqualTo("QA_AUTOMATION");
    }

    @Test
    void shouldReturn400ForInvalidPayload() {
        CreateUserRequest request = CreateUserRequests.invalidEmailUser()
                .withName("Invalid User")
                .build();

        Response response = usersClient.createUser(request);

        response.then()
                .statusCode(400)
                .contentType(ContentType.JSON)
                .body("error", equalTo("invalid_email"));
    }

    @Test
    void shouldReturn401WhenProfileTokenIsMissing() {
        Response response = usersClient.getProfile();

        response.then()
                .statusCode(401)
                .contentType(ContentType.JSON)
                .body("error", equalTo("missing_token"));
    }

    @Test
    void shouldReturn401WhenProfileTokenIsInvalid() {
        Response response = invalidTokenUsersClient.getProfile();

        response.then()
                .statusCode(401)
                .contentType(ContentType.JSON)
                .body("error", equalTo("invalid_token"));
    }

    @Test
    void shouldReturnProfileWhenTokenIsValid() {
        Response response = authenticatedUsersClient.getProfile();

        response.then()
                .statusCode(200)
                .contentType(ContentType.JSON);

        UserResponse userResponse = response.as(UserResponse.class);
        assertThat(userResponse.id()).isEqualTo(1);
        assertThat(userResponse.name()).isEqualTo("Francisco");
        assertThat(userResponse.email()).isEqualTo("francisco@example.com");
        assertThat(userResponse.role()).isEqualTo("QA_AUTOMATION");
    }
}
