package com.franciscotrabucco.practice.api.support;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class FakeUsersApi {
    public static final String VALID_TOKEN = "valid-test-token";
    public static final String VALID_EMAIL = "francisco@example.com";
    public static final String VALID_PASSWORD = "password123";

    private final HttpServer server;
    private final ExecutorService executor;

    private FakeUsersApi(HttpServer server, ExecutorService executor) {
        this.server = server;
        this.executor = executor;
    }

    public static FakeUsersApi start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(0), 0);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        FakeUsersApi api = new FakeUsersApi(server, executor);

        server.createContext("/users/1", exchange -> {
            if (!"GET".equals(exchange.getRequestMethod())) {
                api.sendJson(exchange, 405, """
                        {"error":"method_not_allowed"}
                        """);
                return;
            }

            api.sendJson(exchange, 200, """
                    {
                      "id": 1,
                      "name": "Francisco",
                      "email": "francisco@example.com",
                      "role": "QA_AUTOMATION"
                    }
                    """);
        });

        server.createContext("/users/999", exchange -> api.sendJson(exchange, 404, """
                {"error":"user_not_found"}
                """));

        server.createContext("/users", exchange -> {
            if (!"POST".equals(exchange.getRequestMethod())) {
                api.sendJson(exchange, 405, """
                        {"error":"method_not_allowed"}
                        """);
                return;
            }

            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            if (!body.contains("@")) {
                api.sendJson(exchange, 400, """
                        {"error":"invalid_email"}
                        """);
                return;
            }

            api.sendJson(exchange, 201, """
                    {
                      "id": 2,
                      "name": "New User",
                      "email": "new.user@example.com",
                      "role": "QA_AUTOMATION"
                    }
                    """);
        });

        server.createContext("/auth/login", exchange -> {
            if (!"POST".equals(exchange.getRequestMethod())) {
                api.sendJson(exchange, 405, """
                        {"error":"method_not_allowed"}
                        """);
                return;
            }

            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            if (!body.contains(VALID_EMAIL) || !body.contains(VALID_PASSWORD)) {
                api.sendJson(exchange, 401, """
                        {"error":"invalid_credentials"}
                        """);
                return;
            }

            api.sendJson(exchange, 200, """
                    {
                      "token": "valid-test-token"
                    }
                    """);
        });

        server.createContext("/profile", exchange -> {
            if (!"GET".equals(exchange.getRequestMethod())) {
                api.sendJson(exchange, 405, """
                        {"error":"method_not_allowed"}
                        """);
                return;
            }

            String authorizationHeader = exchange.getRequestHeaders().getFirst("Authorization");
            if (authorizationHeader == null || authorizationHeader.isBlank()) {
                api.sendJson(exchange, 401, """
                        {"error":"missing_token"}
                        """);
                return;
            }

            if (!authorizationHeader.equals("Bearer " + VALID_TOKEN)) {
                api.sendJson(exchange, 401, """
                        {"error":"invalid_token"}
                        """);
                return;
            }

            api.sendJson(exchange, 200, """
                    {
                      "id": 1,
                      "name": "Francisco",
                      "email": "francisco@example.com",
                      "role": "QA_AUTOMATION"
                    }
                    """);
        });

        server.setExecutor(executor);
        server.start();
        return api;
    }

    public String baseUrl() {
        return "http://localhost:" + server.getAddress().getPort();
    }

    public void stop() {
        server.stop(0);
        executor.shutdownNow();
    }

    private void sendJson(HttpExchange exchange, int statusCode, String responseBody) throws IOException {
        byte[] response = responseBody.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(statusCode, response.length);
        try (OutputStream outputStream = exchange.getResponseBody()) {
            outputStream.write(response);
        }
    }
}
