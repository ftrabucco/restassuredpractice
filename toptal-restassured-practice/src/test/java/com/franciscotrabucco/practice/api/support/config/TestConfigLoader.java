package com.franciscotrabucco.practice.api.support.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TestConfigLoader {
    private static final Logger logger = LoggerFactory.getLogger(TestConfigLoader.class);

    private TestConfigLoader() {
    }

    public static TestConfig fromEnvironment(
            String defaultBaseUrl,
            String defaultUserEmail,
            String defaultUserPassword
    ) {
        logger.info("Loading test configuration from environment variables");

        return new TestConfig(
                valueOrDefault("API_BASE_URL", defaultBaseUrl),
                valueOrDefault("API_USER_EMAIL", defaultUserEmail),
                valueOrDefault("API_USER_PASSWORD", defaultUserPassword)
        );
    }

    private static String valueOrDefault(String name, String defaultValue) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            logger.debug("Environment variable {} is not set; using default value", name);
            return defaultValue;
        }

        logger.debug("Environment variable {} is set; using external value", name);
        return value;
    }
}
