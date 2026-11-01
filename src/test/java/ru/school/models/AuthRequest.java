package ru.school.models;

public record AuthRequest (
    String email,
    String password
) {}
