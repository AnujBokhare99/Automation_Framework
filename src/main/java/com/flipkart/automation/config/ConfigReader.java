package com.flipkart.automation.config;

import com.flipkart.automation.exceptions.FrameworkException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is == null) {
                throw new FrameworkException("config.properties not found in classpath");
            }
            PROPS.load(is);
        } catch (IOException e) {
            throw new FrameworkException("Failed to load config.properties", e);
        }
    }

    private ConfigReader() {}

    public static String getString(String key) {
        String value = System.getProperty(key);
        if (value != null && !value.trim().isEmpty()) return value.trim();

        value = PROPS.getProperty(key);
        if (value == null) throw new FrameworkException("Missing config key: " + key);
        return value.trim();
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(getString(key));
    }

    public static int getInt(String key) {
        return Integer.parseInt(getString(key));
    }
}