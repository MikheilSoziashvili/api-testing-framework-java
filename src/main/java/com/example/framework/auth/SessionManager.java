package com.example.framework.auth;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class SessionManager {
    private static final Map<String, String> cache = new ConcurrentHashMap<>();

    public static String key(String user, String pass) {
        return user + "|" + pass;
    }

    public static String get(String key) {
        return cache.get(key);
    }

    public static void put(String key, String token) {
        cache.put(key, token);
    }

    private SessionManager() {
    }
}
