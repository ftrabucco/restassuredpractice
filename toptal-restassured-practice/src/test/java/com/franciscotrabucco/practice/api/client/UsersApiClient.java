package com.franciscotrabucco.practice.api.client;

import com.franciscotrabucco.practice.api.model.CreateUserRequest;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class UsersApiClient {
    private final String baseUrl;

    public UsersApiClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Response getUserById(int id) {
        return given()
                .spec(requestSpec())
        .when()
                .get("/users/" + id);
    }

    public Response createUser(CreateUserRequest payload) {
        return given()
                .spec(requestSpec())
                .body(payload)
        .when()
                .post("/users");
    }

    public Response getProfile() {
        return given()
                .spec(requestSpec())
        .when()
                .get("/profile");
    }

    public Response getProfile(String token) {
        return given()
                .spec(requestSpec())
                .header("Authorization", "Bearer " + token)
        .when()
                .get("/profile");
    }

    private RequestSpecification requestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .build();
    }
}
