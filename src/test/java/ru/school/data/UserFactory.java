package ru.school.data;

import net.datafaker.Faker;
import ru.school.models.AuthRequest;

public class UserFactory {

    private static final Faker faker = new Faker();

    public static AuthRequest getValidUser() {
        String email = faker.internet().emailAddress();
        String password = faker.internet().password(10, 20);

        return new AuthRequest(email, password);
    }
}
