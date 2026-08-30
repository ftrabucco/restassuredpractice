package com.franciscotrabucco.practice.api.client;

import com.franciscotrabucco.practice.api.model.LoginRequest;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class AuthApiClient {
    private final String baseUrl;

    public AuthApiClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Response login(LoginRequest payload) {
        return given()
                .spec(requestSpec())
                .body(payload)
        .when()
                .post("/auth/login");
    }

    public Response loginUsingGet() {
        return given()
                .spec(requestSpec())
        .when()
                .get("/auth/login");
    }

    private RequestSpecification requestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .build();
    }
}
