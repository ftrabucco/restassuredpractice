package com.franciscotrabucco.practice.api.support;

import com.franciscotrabucco.practice.api.support.filter.ApiLoggingFilter;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class RequestSpecs {
    private RequestSpecs() {
    }

    public static RequestSpecification base(String baseUrl) {
        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .addFilter(new ApiLoggingFilter())
                .build();
    }

    public static RequestSpecification bearerToken(String baseUrl, String token) {
        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + token)
                .addFilter(new ApiLoggingFilter())
                .build();
    }
}
