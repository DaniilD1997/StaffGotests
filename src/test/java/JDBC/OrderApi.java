package JDBC;

import io.restassured.http.ContentType;

import java.util.Map;

import static io.restassured.RestAssured.given;

public final class OrderApi {

    public static final String BASE_URL = "https://shawarma.threadqa.ru/api/v1";

    private OrderApi() {
    }

    public static String login() {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(Map.of("username", "owner", "password", "owner123"))
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract().path("token");
    }

    public static long createOrder(String token) {
        return given()
                .baseUri(BASE_URL)
                .auth().oauth2(token)
                .contentType(ContentType.JSON)
                .body(Map.of("recipeId", 8, "qty", 1, "payment", Map.of("method", "CARD")))
                .when()
                .post("/orders")
                .then()
                .statusCode(201)
                .extract().jsonPath().getLong("id");
    }
}
