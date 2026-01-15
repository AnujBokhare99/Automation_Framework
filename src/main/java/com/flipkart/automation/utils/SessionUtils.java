package com.flipkart.automation.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.flipkart.automation.exceptions.FrameworkException;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class SessionUtils {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private SessionUtils() {}

    public static void saveCookies(WebDriver driver, String filePath) {
        try {
            Set<Cookie> cookies = driver.manage().getCookies();
            List<Map<String, Object>> serialized = cookies.stream().map(SessionUtils::serializeCookie).toList();
            MAPPER.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), serialized);
        } catch (Exception e) {
            throw new FrameworkException("Failed to save cookies to: " + filePath, e);
        }
    }

    public static void loadCookies(WebDriver driver, String filePath) {
        try {
            File f = new File(filePath);
            if (!f.exists()) throw new FrameworkException("Session file not found: " + filePath);

            List<Map<String, Object>> cookies = MAPPER.readValue(f, new TypeReference<List<Map<String, Object>>>() {});
            for (Map<String, Object> c : cookies) {
                driver.manage().addCookie(deserializeCookie(c));
            }
        } catch (Exception e) {
            throw new FrameworkException("Failed to load cookies from: " + filePath, e);
        }
    }

    private static Map<String, Object> serializeCookie(Cookie c) {
        Map<String, Object> m = new HashMap<>();
        m.put("name", c.getName());
        m.put("value", c.getValue());
        m.put("domain", c.getDomain());
        m.put("path", c.getPath());
        m.put("secure", c.isSecure());
        m.put("httpOnly", c.isHttpOnly());
        m.put("expiry", c.getExpiry() == null ? null : c.getExpiry().getTime());
        return m;
    }

    private static Cookie deserializeCookie(Map<String, Object> m) {
        String name = String.valueOf(m.get("name"));
        String value = String.valueOf(m.get("value"));
        String domain = m.get("domain") == null ? null : String.valueOf(m.get("domain"));
        String path = m.get("path") == null ? "/" : String.valueOf(m.get("path"));
        boolean secure = m.get("secure") != null && Boolean.parseBoolean(String.valueOf(m.get("secure")));
        boolean httpOnly = m.get("httpOnly") != null && Boolean.parseBoolean(String.valueOf(m.get("httpOnly")));
        Long expiryMs = m.get("expiry") == null ? null : Long.valueOf(String.valueOf(m.get("expiry")));

        Cookie.Builder b = new Cookie.Builder(name, value).path(path);
        if (domain != null && !domain.trim().isEmpty()) b.domain(domain);
        if (secure) b.isSecure(true);
        if (httpOnly) b.isHttpOnly(true);
        if (expiryMs != null) b.expiresOn(new java.util.Date(expiryMs));
        return b.build();
    }
}