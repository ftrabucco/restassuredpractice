package com.franciscotrabucco.practice.api.support;

import com.franciscotrabucco.practice.api.client.AuthApiClient;
import com.franciscotrabucco.practice.api.model.LoginRequest;
import com.franciscotrabucco.practice.api.model.LoginResponse;
import com.franciscotrabucco.practice.api.support.config.TestConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AuthTokenProvider {
    private static final Logger logger = LoggerFactory.getLogger(AuthTokenProvider.class);

    private final AuthApiClient authClient;
    private final TestConfig config;

    public AuthTokenProvider(AuthApiClient authClient, TestConfig config) {
        this.authClient = authClient;
        this.config = config;
    }

    private String cachedToken;

    public String getValidUserToken() {
        if (cachedToken == null) {
            logger.info("No cached auth token available; requesting a new one");
            cachedToken = loginAndExtractToken();
        } else {
            logger.debug("Using cached auth token");
        }

        return cachedToken;
    }

    public String loginAndExtractToken() {
        logger.info("Authenticating test user {}", config.userEmail());

        LoginRequest request = new LoginRequest(
                config.userEmail(),
                config.userPassword()
        );

        return authClient.login(request)
                .as(LoginResponse.class)
                .token();
    }
}
