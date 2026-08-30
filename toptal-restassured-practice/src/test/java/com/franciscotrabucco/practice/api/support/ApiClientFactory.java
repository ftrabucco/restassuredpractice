package com.franciscotrabucco.practice.api.support;

import com.franciscotrabucco.practice.api.client.AuthApiClient;
import com.franciscotrabucco.practice.api.client.UsersApiClient;

public class ApiClientFactory {

    private final String baseUrl;
    private final AuthTokenProvider tokenProvider;

    public ApiClientFactory(String baseUrl) {
        this.baseUrl = baseUrl;
        this.tokenProvider = new AuthTokenProvider(new AuthApiClient(baseUrl));
    }

    public UsersApiClient usersClient() {
        return new UsersApiClient(RequestSpecs.base(baseUrl));
    }

    public UsersApiClient authenticatedUsersClient() {
        String token = tokenProvider.getValidUserToken();
        return new UsersApiClient(RequestSpecs.bearerToken(baseUrl, token));
    }

    public UsersApiClient invalidTokenUsersClient() {
        return new UsersApiClient(RequestSpecs.bearerToken(baseUrl, "invalid_token"));
    }
}
