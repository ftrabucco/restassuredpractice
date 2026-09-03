package com.franciscotrabucco.practice.api.test;

import com.franciscotrabucco.practice.api.client.UsersApiClient;
import com.franciscotrabucco.practice.api.model.CreateUserRequest;
import com.franciscotrabucco.practice.api.model.UserResponse;
import com.franciscotrabucco.practice.api.support.ApiClientFactory;
import com.franciscotrabucco.practice.api.support.FakeUsersApi;
import com.franciscotrabucco.practice.api.support.config.TestConfig;
import com.franciscotrabucco.practice.api.support.config.TestConfigLoader;
import com.franciscotrabucco.practice.api.support.factory.CreateUserRequests;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.equalTo;

@Epic("REST Assured Practice")
@Feature("Users API")
class UsersApiTest {
    private static final Logger logger = LoggerFactory.getLogger(UsersApiTest.class);

    private static FakeUsersApi api;
    private static UsersApiClient usersClient;
    private static UsersApiClient invalidTokenUsersClient;
    private static UsersApiClient authenticatedUsersClient;

    @BeforeAll
    static void startApi() throws Exception {
        api = FakeUsersApi.start();
        logger.info("Started fake users API at {}", api.baseUrl());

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
        logger.info("Stopping fake users API");
        api.stop();
    }

    @Test
    void shouldGetUserById() {
        logger.info("Validating GET /users/1 happy path");
        Response response = usersClient.getUserById(1);

        response.then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body(matchesJsonSchemaInClasspath("schemas/user-response-schema.json"));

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
                .log().ifValidationFails()
                .statusCode(404)
                .contentType(ContentType.JSON)
                .body(matchesJsonSchemaInClasspath("schemas/error-response-schema.json"))
                .body("error", equalTo("user_not_found"));
    }

    @Test
    void shouldCreateUser() {
        logger.info("Validating POST /users happy path");
        CreateUserRequest request = CreateUserRequests
                .validUser()
                .build();

        Response response = usersClient.createUser(request);

        response.then()
                .statusCode(201)
                .contentType(ContentType.JSON)
                .body(matchesJsonSchemaInClasspath("schemas/user-response-schema.json"));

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
                .body(matchesJsonSchemaInClasspath("schemas/error-response-schema.json"))
                .body("error", equalTo("invalid_email"));
    }

    @Test
    void shouldReturn401WhenProfileTokenIsMissing() {
        Response response = usersClient.getProfile();

        response.then()
                .statusCode(401)
                .contentType(ContentType.JSON)
                .body(matchesJsonSchemaInClasspath("schemas/error-response-schema.json"))
                .body("error", equalTo("missing_token"));
    }

    @Test
    void shouldReturn401WhenProfileTokenIsInvalid() {
        Response response = invalidTokenUsersClient.getProfile();

        response.then()
                .statusCode(401)
                .contentType(ContentType.JSON)
                .body(matchesJsonSchemaInClasspath("schemas/error-response-schema.json"))
                .body("error", equalTo("invalid_token"));
    }

    @Test
    void shouldReturnProfileWhenTokenIsValid() {
        Response response = authenticatedUsersClient.getProfile();

        response.then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body(matchesJsonSchemaInClasspath("schemas/user-response-schema.json"));

        UserResponse userResponse = response.as(UserResponse.class);
        assertThat(userResponse.id()).isEqualTo(1);
        assertThat(userResponse.name()).isEqualTo("Francisco");
        assertThat(userResponse.email()).isEqualTo("francisco@example.com");
        assertThat(userResponse.role()).isEqualTo("QA_AUTOMATION");
    }
}
