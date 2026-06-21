package com.parabank.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (FileInputStream fileInputStream = new FileInputStream("src/test/resources/config/config.properties")) {
            PROPERTIES.load(fileInputStream);
        } catch (IOException exception) {
            throw new RuntimeException("Unable to load config.properties file.", exception);
        }
    }

    private ConfigReader() {
    }

    public static String getProperty(String key) {
        String value = System.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            value = PROPERTIES.getProperty(key);
        }
        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("Missing config property: " + key);
        }
        return value.trim();
    }

    public static int getTimeout() {
        return Integer.parseInt(getProperty("timeout"));
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless"));
    }
}
