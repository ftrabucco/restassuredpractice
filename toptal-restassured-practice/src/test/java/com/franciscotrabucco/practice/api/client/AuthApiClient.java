package com.franciscotrabucco.practice.api.client;

import com.franciscotrabucco.practice.api.model.LoginRequest;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;
import static com.franciscotrabucco.practice.api.support.RequestSpecs.base;

public class AuthApiClient {
    private final RequestSpecification requestSpec;

    public AuthApiClient(String baseUrl) {
        this(base(baseUrl));
    }

    public AuthApiClient(RequestSpecification requestSpec) {
        this.requestSpec = requestSpec;
    }

    public Response login(LoginRequest payload) {
        return given()
                .spec(requestSpec)
                .body(payload)
        .when()
                .post("/auth/login");
    }

    public Response loginUsingGet() {
        return given()
                .spec(requestSpec)
        .when()
                .get("/auth/login");
    }
}
