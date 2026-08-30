package com.franciscotrabucco.practice.api.client;

import com.franciscotrabucco.practice.api.model.CreateUserRequest;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;
import static com.franciscotrabucco.practice.api.support.RequestSpecs.base;

public class UsersApiClient {
    private final RequestSpecification requestSpec;

    public UsersApiClient(String baseUrl) {
        this(base(baseUrl));
    }

    public UsersApiClient(RequestSpecification requestSpec) {
        this.requestSpec = requestSpec;
    }

    public Response getUserById(int id) {
        return given()
                .spec(requestSpec)
        .when()
                .get("/users/" + id);
    }

    public Response createUser(CreateUserRequest payload) {
        return given()
                .spec(requestSpec)
                .body(payload)
        .when()
                .post("/users");
    }

    public Response getProfile() {
        return given()
                .spec(requestSpec)
        .when()
                .get("/profile");
    }
}
