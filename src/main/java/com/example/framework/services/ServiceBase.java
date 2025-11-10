package com.example.framework.services;

import com.example.framework.auth.SessionManager;
import com.example.framework.config.Env;
import com.example.framework.http.HttpClient;
import com.example.framework.http.ResponseEx;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public abstract class ServiceBase {
    protected final String baseUrl;
    protected RequestSpecification defaultSpec;

    protected ServiceBase(String resource) {
        this.baseUrl = Env.BASE_URL() + resource;
        this.defaultSpec = given();
    }

    public void authenticate() {
        String user = Env.USER();
        String pass = Env.PASSWORD();
        if (user.isBlank() || pass.isBlank()) {
            throw new IllegalStateException("Missing USER/PASSWORD for authentication");
        }
        String cacheKey = SessionManager.key(user, pass);
        String cached = SessionManager.get(cacheKey);
        if (cached != null) {
            this.defaultSpec = this.defaultSpec.header("Cookie", "token=" + cached);
            return;
        }
        var res = HttpClient.post(Env.BASE_URL() + "/auth",
                new Credentials(user, pass),
                HttpClient.base());

        if (res.status() != 200) {
            throw new IllegalStateException("Auth failed: " + res.asString());
        }
        String token = res.raw.jsonPath().getString("token");
        SessionManager.put(cacheKey, token);
        this.defaultSpec = this.defaultSpec.header("Cookie", "token=" + token);
    }

    protected ResponseEx get(String url) {
        return HttpClient.get(url, this.defaultSpec);
    }

    protected ResponseEx post(String url, Object body) {
        return HttpClient.post(url, body, this.defaultSpec);
    }

    protected ResponseEx put(String url, Object body) {
        return HttpClient.put(url, body, this.defaultSpec);
    }

    protected ResponseEx delete(String url) {
        return HttpClient.delete(url, this.defaultSpec);
    }

    private record Credentials(String username, String password) {
    }
}
