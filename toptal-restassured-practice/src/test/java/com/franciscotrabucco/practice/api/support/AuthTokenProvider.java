package com.franciscotrabucco.practice.api.support;

import com.franciscotrabucco.practice.api.client.AuthApiClient;
import com.franciscotrabucco.practice.api.model.LoginRequest;
import com.franciscotrabucco.practice.api.model.LoginResponse;
import com.franciscotrabucco.practice.api.support.config.TestConfig;

public class AuthTokenProvider {
    private final AuthApiClient authClient;
    private final TestConfig config;

    public AuthTokenProvider(AuthApiClient authClient, TestConfig config) {
        this.authClient = authClient;
        this.config=config;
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
                config.userEmail(),
                config.userPassword()
        );
        return authClient.login(request)
                .as(LoginResponse.class)
                .token();
    }
}
