package com.example.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class CreateUserTest extends BaseTest {

    private static final long RESPONSE_TIME_LIMIT = 2000L;

    static Stream<UserData> userProvider() {
        return UserTestData.allUsers().stream();
    }

    @ParameterizedTest
    @MethodSource("userProvider")
    void shouldCreateUserSuccessfully(UserData user) {
        //System.out.println("X-API-Key "+API_KEY);
        given()
                .spec(authSpec())
                .body(user)
                .log().all()
                .when()
                .post("/api/users")
                .then()
                .log().all()
                .statusCode(201)
                .body(matchesJsonSchemaInClasspath("create_user_schema.json"))
                .body("name", equalTo(user.getName()))
                .body("job", equalTo(user.getJob()))
                .body("id", notNullValue())
                .body("createdAt", notNullValue())
                .time(lessThan(RESPONSE_TIME_LIMIT));
    }
}