package com.franciscotrabucco.practice.examples.payments;

import com.franciscotrabucco.practice.api.support.RequestSpecs;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@Epic("REST Assured Practice")
@Feature("Payments Stub")
class PaymentsStubTest {
    private static StubPaymentsApi paymentsApi;
    private static RequestSpecification requestSpec;

    @BeforeAll
    static void startApi() throws Exception {
        paymentsApi = StubPaymentsApi.start();
        requestSpec = RequestSpecs.base(paymentsApi.baseUrl());
    }

    @AfterAll
    static void stopApi() {
        paymentsApi.stop();
    }

    @Test
    void shouldReturnPreparedApprovedPaymentResponse() {
        given()
                .spec(requestSpec)
        .when()
                .get("/payments/approved")
        .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("paymentId", equalTo("pay-123"))
                .body("status", equalTo("APPROVED"));
    }

    @Test
    void shouldReturnPreparedDeclinedPaymentResponse() {
        given()
                .spec(requestSpec)
        .when()
                .get("/payments/declined")
        .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("paymentId", equalTo("pay-456"))
                .body("status", equalTo("DECLINED"));
    }

    @Test
    void shouldReturnPreparedUnavailablePaymentResponse() {
        given()
                .spec(requestSpec)
        .when()
                .get("/payments/unavailable")
        .then()
                .statusCode(503)
                .contentType(ContentType.JSON)
                .body("error", equalTo("payment_provider_unavailable"));
    }
}
