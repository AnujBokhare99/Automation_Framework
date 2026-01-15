package com.flipkart.automation.utils;

import org.testng.annotations.DataProvider;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class TestDataProviders {
    private TestDataProviders() {}

    @DataProvider(name = "users", parallel = false)
    public static Iterator<Object[]> users() {
        List<Map<String, Object>> data = JsonDataUtils.readList("testdata/users.json");
        return data.stream().map(m -> new Object[]{m}).iterator();
    }

    @DataProvider(name = "products", parallel = true)
    public static Iterator<Object[]> products() {
        List<Map<String, Object>> data = JsonDataUtils.readList("testdata/products.json");
        return data.stream().map(m -> new Object[]{m}).iterator();
    }
}
