package com.example.framework.config;

import io.github.cdimascio.dotenv.Dotenv;

public final class Env {
    private static final Dotenv DOTENV = Dotenv.configure().ignoreIfMissing().load();

    public static String BASE_URL() {
        String v = prop("BASEURL", "");
        if (v == null || v.isBlank()) {
            throw new IllegalStateException("Missing BASEURL. Set it in .env or pass -DBASEURL=...");
        }
        return v;
    }

    public static String USER() {
        return prop("USER", "");
    }

    public static String PASSWORD() {
        return prop("PASSWORD", "");
    }

    private static String prop(String key, String def) {
        String v = System.getProperty(key);
        if (v != null && !v.isBlank()) return v;
        v = System.getenv(key);
        if (v != null && !v.isBlank()) return v;
        v = DOTENV.get(key);
        return (v == null || v.isBlank()) ? def : v;
    }

    private Env() {
    }
}
