package apiTests;

import Selenoid.BrowserType;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import lombok.Data;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

@Tag("API")
public class APIGoStaffTest extends TestBaseApi{

    @BeforeAll
    public static void setUp(){
        RestAssured.baseURI = "https://staff-go.ru/";
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
    }

    @Test
    public void getVacancies(){
        List<String> names = given()
                .get("api/vacancies/categories")
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getList("name", String.class);
        Assertions.assertTrue(!names.isEmpty());
        Assertions.assertTrue(names.contains("Горничная"));
    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3})
    public void getVacanciesWithLimit(int limitInt){
        List<String> response = given().queryParam("limit",limitInt)
                .queryParam("offset",0)
                .queryParam("mode","employee")
                .queryParam("employmentType","NotSet")
                .when()
                .get("api/vacancies")
                .then()
                .statusCode(200).extract().jsonPath().getList("vacancyList.position", String.class);

        Assertions.assertFalse(response.isEmpty());
        Assertions.assertEquals(limitInt, response.size());
    }

    @Test
    public void forgotPassword(){
        Map<String,String> payload = new HashMap<>();
        payload.put("email","Qwerty@mail.ru");
        given().contentType("application/json")
                .body(payload).post("api/profile/forgot-password")
                .then()
                .statusCode(200);
    }
}
