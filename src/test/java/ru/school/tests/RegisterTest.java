package ru.school.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("register")
public class RegisterTest extends BaseTest{

    @Test
    @Tag("Успешная регистрация на новый email")
    void testSuccessRegister() {

        Response response = authApiClient.register(user);

        assertEquals(
                201,
                response.statusCode(),
                "Не удалось зарегистрировать пользователя"
        );

        assertEquals(
                user.email(),
                response.jsonPath().getString("user.email"),
                "Не совпадают email пользователя"
        );

        assertNotNull(
                response.jsonPath().getString("user.id"),
                "ID пользователя равен null"
        );

        assertFalse(
                response.jsonPath().getString("accessToken").isEmpty()
        );

        assertFalse(
                response.jsonPath().getString("refreshToken").isEmpty()
        );
    }

    @Test
    @Tag("Попытка зарегистрироваться на занятый email")
    void testDuplicateEmailRegister() {

        Response firstSuccessRegisterResponse = authApiClient.register(user);

        assertEquals(
                201,
                firstSuccessRegisterResponse.statusCode(),
                "Не удалось зарегистрировать пользователя"
        );

        Response secondRegistrationAttempt = authApiClient.register(user);

        assertEquals(
                400,
                secondRegistrationAttempt.statusCode(),
                "Пользователь зарегистрировался"
        );

        assertEquals(
                "Bad Request",
                secondRegistrationAttempt.jsonPath().getString("message"),
                "Соощение об ошибке неверное"
        );
    }
}
