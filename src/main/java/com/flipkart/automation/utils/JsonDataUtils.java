package com.flipkart.automation.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.flipkart.automation.exceptions.FrameworkException;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

public final class JsonDataUtils {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonDataUtils() {}

    public static List<Map<String, Object>> readList(String classpathResource) {
        try (InputStream is = JsonDataUtils.class.getClassLoader().getResourceAsStream(classpathResource)) {
            if (is == null) throw new FrameworkException("Test data not found: " + classpathResource);
            return MAPPER.readValue(is, new TypeReference<List<Map<String, Object>>>() {});
        } catch (Exception e) {
            throw new FrameworkException("Failed to read json: " + classpathResource, e);
        }
    }
}
