package com.example.tests;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;


public final class UserTestData {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static List<UserData> allUsers() {
        try (InputStream is = UserTestData.class.getClassLoader().getResourceAsStream("users.json")) {
            if (is == null) throw new RuntimeException("File users.json not found!");
            return MAPPER.readValue(is, new TypeReference<List<UserData>>() {
            });
        } catch (Exception e) {
            throw new RuntimeException("Cannot load test data from users.json", e);
        }
    }
}