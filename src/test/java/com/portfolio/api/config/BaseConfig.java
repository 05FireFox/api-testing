package com.portfolio.api.config;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;

public class BaseConfig {
    
    @BeforeClass
    public void setup() {
        // Set the base URI and base path for all requests
        RestAssured.baseURI = "https://reqres.in";
        RestAssured.basePath = "/api";

        // Create a default request specification
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();

        // Note: We avoid setting a global expected ContentType here because endpoints 
        // returning 204 No Content (like DELETE) will not have a JSON Content-Type, 
        // which would cause an early failure before validating the status code.
    }
}
