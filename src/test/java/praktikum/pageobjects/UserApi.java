package praktikum.pageobjects;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UserApi {

    @Step("Создание пользователя")
    public Response createUser(User user) {
        return RestAssured.given()
                .contentType("application/json")
                .body(user)
                .when()
                .post("/api/auth/register");
    }

    @Step("Авторизация пользователя")
    public Response loginUser(User user) {
        return RestAssured.given()
                .contentType("application/json")
                .body(user)
                .when()
                .post("/api/auth/login");
    }

    @Step("Удаление пользователя")
    public Response deleteUser(String userId) {
        return RestAssured.delete("/api/auth/user/" + userId);
    }

    public String extractAndFormatToken(Response response) {
        return "Bearer " + response.jsonPath().getString("access_token");
    }
}