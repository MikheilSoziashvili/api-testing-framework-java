package com.example.tests.users;

import com.example.framework.config.Env;
import com.example.framework.http.HttpClient;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

@Listeners({AllureTestNg.class})
public class HealthCheckTest {

    @Test(groups = {"smoke"})
    public void health_2xx() {
        var res = HttpClient.get(Env.BASE_URL(), HttpClient.base());
        assertTrue(res.status() >= 200 && res.status() < 400, res.asString());
    }
}
