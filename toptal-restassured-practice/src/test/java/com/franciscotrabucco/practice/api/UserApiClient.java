package com.franciscotrabucco.practice.api;

import static io.restassured.RestAssured.given;

import com.franciscotrabucco.practice.api.model.CreateUserRequest;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class UserApiClient {

     private final String baseUrl;
     
     public UserApiClient(String baseUrl) {
         this.baseUrl = baseUrl;
     }

    Response getUserById(int id){
        return given()
                .baseUri(baseUrl)
            .when()
                .get("/users/" + id);
     }

    Response createUser(CreateUserRequest payload){
        return given()
                .baseUri(baseUrl)
                .contentType("application/json")
            .body(payload)
                .when()
                .post("/users");
     }

     
}
