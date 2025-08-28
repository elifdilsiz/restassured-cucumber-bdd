package com.elifdilsiz.booker;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;

public abstract class BaseSpec {
    protected final RequestSpecification spec;

    protected BaseSpec() {
        String baseUrl = System.getProperty("api.base", "https://restful-booker.herokuapp.com");
        int timeout = Integer.getInteger("api.timeout", 10000);

        RestAssuredConfig cfg = RestAssuredConfig.config().httpClient(
                HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", timeout)
                        .setParam("http.socket.timeout", timeout)
                        .setParam("http.connection-manager.timeout", (long) timeout)
                        .setParam("http.protocol.expect-continue", false)
        );

        this.spec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType("application/json")
                .addHeader("Accept", "application/json")
                .addHeader("User-Agent", "curl/8.7.1")
                .addHeader("Connection", "close")
                .setConfig(cfg)
                .addFilter(new RequestLoggingFilter(LogDetail.ALL))
                .addFilter(new ResponseLoggingFilter(LogDetail.ALL))
                .build();
    }
}
