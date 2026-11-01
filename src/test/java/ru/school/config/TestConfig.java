package ru.school.config;

public final class TestConfig {

    private TestConfig() {
    }

    public static final String BASE_URL = System.getProperty("base.url", "http://2.59.41.2:7320");
}
