package com.example.tests.hooks;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class RootHooks {
  @BeforeSuite
  public void beforeAll() {
    // Warmup or health ping if desired
     // init base URI
  }

  @AfterSuite
  public void afterAll() {
    // clean up if needed
  }
}
