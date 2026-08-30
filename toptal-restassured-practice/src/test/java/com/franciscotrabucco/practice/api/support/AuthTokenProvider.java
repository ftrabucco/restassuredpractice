package com.franciscotrabucco.practice.api.support;

import com.franciscotrabucco.practice.api.client.AuthApiClient;
import com.franciscotrabucco.practice.api.model.LoginRequest;
import com.franciscotrabucco.practice.api.model.LoginResponse;

public class AuthTokenProvider {
    private final AuthApiClient authClient;

    public AuthTokenProvider(AuthApiClient authClient) {
        this.authClient = authClient;
    }

    private String cachedToken;

    public String getValidUserToken() {
        if (cachedToken == null) {
            cachedToken = loginAndExtractToken();
        }

        return cachedToken;
    }

    public String loginAndExtractToken() {
        LoginRequest request = new LoginRequest(
                FakeUsersApi.VALID_EMAIL,
                FakeUsersApi.VALID_PASSWORD
        );

        return authClient.login(request)
                .as(LoginResponse.class)
                .token();
    }
}
