package com.example.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GetUsersTest extends BaseTest {

    @Test
    void shouldGetListOfUsersSuccessfully() {
        Response response = given()
                .spec(authSpec())
                .log().all()
                .queryParam("page", 2)
                .when()
                .log().all()
                .get("/api/users")
                .then()
                .log().all()
                .statusCode(200)

                //Assertions for data types ---
                .body("page", instanceOf(Integer.class))
                .body("per_page", instanceOf(Integer.class))
                .body("total", instanceOf(Integer.class))
                .body("total_pages", instanceOf(Integer.class))
                .body("data", instanceOf(List.class))
                .body("data[0].id", instanceOf(Integer.class))
                .body("data[0].email", instanceOf(String.class))
                .body("data[0].first_name", instanceOf(String.class))
                .body("data[0].last_name", instanceOf(String.class))
                // ------------------------------------------------------

                // Assert last_name for the first and second user
                .body("data[0].last_name", notNullValue())
                .body("data[1].last_name", notNullValue())
                .extract().response();

        // Task requirement: Count number of received users in "data" and compare to "total"
        int totalInDb = response.path("total");
        List<Object> usersOnPage = response.path("data");
        int perPage = response.path("per_page");

        System.out.println("Total in DB: " + totalInDb + ", Received on page: " + usersOnPage.size());

        // Assert: Compare received users count with the total value (as per specific task wording)
        assertTrue(usersOnPage.size() <= totalInDb,
                "Number of received users on one page should be less than or equal to the total count in database");

        // Assert: Ensure page size matches the expected per_page value for pagination consistency
        assertEquals(perPage, usersOnPage.size(),
                "The number of users in 'data' array does not match the 'per_page' value");
    }
}