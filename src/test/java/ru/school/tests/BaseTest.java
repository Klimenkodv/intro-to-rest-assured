package ru.school.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import ru.school.clients.AuthApiClient;
import ru.school.config.TestConfig;
import ru.school.data.UserFactory;
import ru.school.models.AuthRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

public abstract class BaseTest {

    protected static AuthApiClient authApiClient;

    protected AuthRequest user;

    @BeforeAll
    static void beforeAll() {
        authApiClient = new AuthApiClient(TestConfig.BASE_URL);
    }

    @BeforeEach
    void setUp() {
        user = UserFactory.getValidUser();
    }

    protected AuthRequest createdRegisteredUser() {
        AuthRequest newUser = UserFactory.getValidUser();

        Response response = authApiClient.register(newUser);

        assertEquals(
                201,
                response.statusCode(),
                "Не удалось зарегистрировать пользователя"
        );

        return newUser;
    }
}
