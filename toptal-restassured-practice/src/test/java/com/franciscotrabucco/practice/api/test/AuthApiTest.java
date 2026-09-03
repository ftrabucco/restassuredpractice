package com.franciscotrabucco.practice.api.test;

import com.franciscotrabucco.practice.api.client.AuthApiClient;
import com.franciscotrabucco.practice.api.model.LoginRequest;
import com.franciscotrabucco.practice.api.model.LoginResponse;
import com.franciscotrabucco.practice.api.support.FakeUsersApi;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.equalTo;

@Epic("REST Assured Practice")
@Feature("Authentication API")
class AuthApiTest {
    private static FakeUsersApi api;
    private static AuthApiClient authClient;

    @BeforeAll
    static void startApi() throws Exception {
        api = FakeUsersApi.start();
        authClient = new AuthApiClient(api.baseUrl());
    }

    @AfterAll
    static void stopApi() {
        api.stop();
    }

    @Test
    void shouldLoginSuccessfully() {
        LoginRequest request = new LoginRequest(FakeUsersApi.VALID_EMAIL, FakeUsersApi.VALID_PASSWORD);

        Response response = authClient.login(request);

        response.then()
                .statusCode(200)
                .contentType(ContentType.JSON);

        LoginResponse loginResponse = response.as(LoginResponse.class);
        assertThat(loginResponse.token()).isNotEmpty();
    }

    @Test
    void shouldReturn401ForInvalidCredentials() {
        LoginRequest request = new LoginRequest("wrong_email", FakeUsersApi.VALID_PASSWORD);

        Response response = authClient.login(request);

        response.then()
                .statusCode(401)
                .contentType(ContentType.JSON)
                .body("error", equalTo("invalid_credentials"));
    }

    @Test
    void shouldReturn405ForInvalidHttpMethod() {
        Response response = authClient.loginUsingGet();

        response.then()
                .statusCode(405)
                .contentType(ContentType.JSON)
                .body("error", equalTo("method_not_allowed"));
    }
}
