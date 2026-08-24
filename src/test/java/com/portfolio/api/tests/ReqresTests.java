package com.portfolio.api.tests;

import com.portfolio.api.config.BaseConfig;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ReqresTests extends BaseConfig {

    @Test(description = "Verify successful GET request to fetch a list of users")
    public void testGetUsersList() {
        given()
            .queryParam("page", 2)
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .body("page", equalTo(2))
            .body("data", not(empty()))
            .body("data[0].id", notNullValue())
            .body("data[0].email", notNullValue());
    }

    @Test(description = "Verify successful POST request to create a user and validate JSON schema")
    public void testCreateUser() {
        String requestBody = "{\n" +
                "    \"name\": \"morpheus\",\n" +
                "    \"job\": \"leader\"\n" +
                "}";

        given()
            .body(requestBody)
        .when()
            .post("/users")
        .then()
            .statusCode(201)
            .body("name", equalTo("morpheus"))
            .body("job", equalTo("leader"))
            .body("id", notNullValue())
            // Validate the response against the JSON Schema
            .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/create_user_schema.json"));
    }

    @Test(description = "Verify successful PUT request to update a user")
    public void testUpdateUser() {
        String requestBody = "{\n" +
                "    \"name\": \"morpheus\",\n" +
                "    \"job\": \"zion resident\"\n" +
                "}";

        given()
            .body(requestBody)
        .when()
            .put("/users/2")
        .then()
            .statusCode(200)
            .body("name", equalTo("morpheus"))
            .body("job", equalTo("zion resident"))
            .body("updatedAt", notNullValue());
    }

    @Test(description = "Verify negative test - Fetch user that doesn't exist expecting 404")
    public void testUserNotFound() {
        // reqres.in returns a 404 with an empty JSON object when a user doesn't exist
        given()
        .when()
            .get("/users/234234")
        .then()
            .statusCode(404)
            .body("isEmpty()", is(true));
    }

    @Test(description = "Verify deliberate failure to simulate a defect - Expecting wrong status code")
    public void testIntentionalFailure() {
        // Intentionally failing test. The actual status is 204 (No Content), but we expect 200.
        given()
        .when()
            .delete("/users/2")
        .then()
            .statusCode(200); // Should be 204
    }
}
