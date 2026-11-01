package ru.school.models;

public record AuthResponse (
        String accessToken,
        String refreshToken,
        User user
) {
    public record User (
            String email,
            Long id
    ) {}
}
