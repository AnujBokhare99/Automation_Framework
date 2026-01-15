package com.flipkart.automation.utils;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class TestDataSuppliers {
    private TestDataSuppliers() {}

    public static Iterator<Object[]> users() {
        List<Map<String, Object>> data = JsonDataUtils.readList("testdata/users.json");
        return data.stream().map(m -> new Object[]{m}).iterator();
    }

    public static Iterator<Object[]> products() {
        List<Map<String, Object>> data = JsonDataUtils.readList("testdata/products.json");
        return data.stream().map(m -> new Object[]{m}).iterator();
    }
}