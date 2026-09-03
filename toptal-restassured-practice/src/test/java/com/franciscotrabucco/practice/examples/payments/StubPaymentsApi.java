package com.franciscotrabucco.practice.examples.payments;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class StubPaymentsApi {
    private final HttpServer server;
    private final ExecutorService executor;

    private StubPaymentsApi(HttpServer server, ExecutorService executor) {
        this.server = server;
        this.executor = executor;
    }

    public static StubPaymentsApi start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(0), 0);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        StubPaymentsApi api = new StubPaymentsApi(server, executor);

        server.createContext("/payments/approved", exchange -> api.sendJson(exchange, 200, """
                {
                  "paymentId": "pay-123",
                  "status": "APPROVED"
                }
                """));

        server.createContext("/payments/declined", exchange -> api.sendJson(exchange, 200, """
                {
                  "paymentId": "pay-456",
                  "status": "DECLINED"
                }
                """));

        server.createContext("/payments/unavailable", exchange -> api.sendJson(exchange, 503, """
                {
                  "error": "payment_provider_unavailable"
                }
                """));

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
