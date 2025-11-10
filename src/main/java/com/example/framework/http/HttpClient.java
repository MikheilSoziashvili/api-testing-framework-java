package com.example.framework.http;

import com.example.framework.config.Env;
import io.restassured.RestAssured;
import io.restassured.config.EncoderConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public final class HttpClient {

    static {
        RestAssured.baseURI = Env.BASE_URL();

        EncoderConfig encoderConfig = EncoderConfig.encoderConfig()
                .defaultContentCharset("UTF-8")
                .appendDefaultContentCharsetToContentTypeIfUndefined(false);

        RestAssured.config = RestAssuredConfig.config()
                .encoderConfig(encoderConfig);
    }

    public static RequestSpecification base() {
        return given()
                .relaxedHTTPSValidation()
                .header("Accept", "application/json")
                .contentType("application/json")
                .log().ifValidationFails();
    }

    public static ResponseEx get(String url, RequestSpecification spec) {
        long start = System.nanoTime();
        var res = spec.get(url);
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;
        return new ResponseEx(res, elapsedMs);
    }

    public static ResponseEx post(String url, Object body, RequestSpecification spec) {
        long start = System.nanoTime();
        var res = spec.body(body).post(url);
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;
        return new ResponseEx(res, elapsedMs);
    }

    public static ResponseEx put(String url, Object body, RequestSpecification spec) {
        long start = System.nanoTime();
        var res = spec.body(body).put(url);
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;
        return new ResponseEx(res, elapsedMs);
    }

    public static ResponseEx delete(String url, RequestSpecification spec) {
        long start = System.nanoTime();
        var res = spec.delete(url);
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;
        return new ResponseEx(res, elapsedMs);
    }

    private HttpClient() {

    }
}
