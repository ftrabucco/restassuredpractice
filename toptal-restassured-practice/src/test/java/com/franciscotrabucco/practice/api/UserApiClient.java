package com.franciscotrabucco.practice.api;

import static io.restassured.RestAssured.given;

import io.restassured.response.ValidatableResponse;

public class UserApiClient {

     private final String baseUrl;
     
     public UserApiClient(String baseUrl) {
         this.baseUrl = baseUrl;
     }

    ValidatableResponse getUserById(int id){
        return given()
                .baseUri(baseUrl)
            .when()
                .get("/users/" + id)
            .then();
     }

    ValidatableResponse createUser(String payload){
        return given()
                .baseUri(baseUrl)
                .contentType("application/json")
            .body(payload)
            .when()
                .post("/users")
            .then();
     }

     
}
