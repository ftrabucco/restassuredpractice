package com.franciscotrabucco.practice.api.support.config;

public final class TestConfigLoader {

    private TestConfigLoader() {
    }

    public static TestConfig fromEnvironment(
            String defaultBaseUrl,
            String defaultUserEmail,
            String defaultUserPassword
    ) {
        return new TestConfig(
                valueOrDefault("API_BASE_URL", defaultBaseUrl),
                valueOrDefault("API_USER_EMAIL", defaultUserEmail),
                valueOrDefault("API_USER_PASSWORD", defaultUserPassword)
        );
    }

    private static String valueOrDefault(String name, String defaultValue) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return value;
    }
}
