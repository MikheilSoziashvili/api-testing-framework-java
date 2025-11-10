package com.example.framework.http;

import io.restassured.response.Response;

public final class ResponseEx {
  public final Response raw;
  public final long responseTime;

  public ResponseEx(Response raw, long responseTime) {
    this.raw = raw;
    this.responseTime = responseTime;
  }

  public int status() { return raw.getStatusCode(); }
  public <T> T jsonPath(String path) { return raw.jsonPath().get(path); }
  public String asString() { return raw.getBody().asString(); }
}
