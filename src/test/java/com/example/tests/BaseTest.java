package com.example.tests;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseTest {

    protected static final String API_KEY = System.getProperty("API_KEY", "pub_2553e0c349a07ca8ba994a29672fe24b");

    private static RequestSpecification sharedAuthSpec;

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://reqres.in";

        if (API_KEY == null || API_KEY.isBlank()) {
            throw new IllegalStateException("FATAL: API_KEY is missing! Please provide it via -DAPI_KEY.");
        }

        sharedAuthSpec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("x-api-key", API_KEY)
                .addHeader("User-Agent", "PostmanRuntime/7.32.3") // Pomáha proti 403 blokovaniu
                .build();
    }

      protected RequestSpecification authSpec() {
        return RestAssured.given().spec(sharedAuthSpec).log().all();
    }
}