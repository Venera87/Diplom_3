package utils;

import io.restassured.response.ValidatableResponse;
import static io.restassured.RestAssured.given;

public class ApiUserClient {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api";

    /**
     * Создаёт пользователя через API.
     * Возвращает ValidatableResponse для проверки статуса.
     */
    public static ValidatableResponse createUser(String email, String password, String name) {
        return given()
                .header("Content-Type", "application/json")
                .body(String.format("{\"email\":\"%s\",\"password\":\"%s\",\"name\":\"%s\"}", email, password, name))
                .post(BASE_URL + "/auth/register").then();
    }

    /**
     * Удаляет пользователя (требует accessToken).
     */
    public static ValidatableResponse deleteUser(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .delete(BASE_URL + "/auth/user").then();
    }

    /**
     * Авторизуется и возвращает accessToken (без префикса 'Bearer ').
     */
    public static String loginUser(String email, String password) {
        return given()
                .header("Content-Type", "application/json")
                .body(String.format("{\"email\":\"%s\",\"password\":\"%s\"}", email, password))
                .post(BASE_URL + "/auth/login")
                .then()
                .extract()
                .path("accessToken"); // API возвращает "accessToken": "..." — без "Bearer"
    }
}