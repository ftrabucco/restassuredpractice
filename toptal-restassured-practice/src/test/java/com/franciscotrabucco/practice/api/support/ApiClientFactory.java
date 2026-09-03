package com.franciscotrabucco.practice.api.support;

import com.franciscotrabucco.practice.api.client.AuthApiClient;
import com.franciscotrabucco.practice.api.client.UsersApiClient;
import com.franciscotrabucco.practice.api.support.config.TestConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApiClientFactory {
    private static final Logger logger = LoggerFactory.getLogger(ApiClientFactory.class);

    private final String baseUrl;
    private final AuthTokenProvider tokenProvider;

    public ApiClientFactory(TestConfig config) {
        this.baseUrl = config.baseUrl();
        this.tokenProvider = new AuthTokenProvider(new AuthApiClient(config.baseUrl()), config);
        logger.info("API clients will target base URL {}", baseUrl);
    }

    public UsersApiClient usersClient() {
        logger.debug("Creating unauthenticated UsersApiClient");
        return new UsersApiClient(RequestSpecs.base(baseUrl));
    }

    public UsersApiClient authenticatedUsersClient() {
        logger.debug("Creating authenticated UsersApiClient");
        String token = tokenProvider.getValidUserToken();
        return new UsersApiClient(RequestSpecs.bearerToken(baseUrl, token));
    }

    public UsersApiClient invalidTokenUsersClient() {
        logger.debug("Creating UsersApiClient with invalid token for negative scenarios");
        return new UsersApiClient(RequestSpecs.bearerToken(baseUrl, "invalid_token"));
    }
}
