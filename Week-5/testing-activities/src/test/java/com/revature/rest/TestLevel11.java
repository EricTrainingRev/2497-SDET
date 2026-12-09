package com.revature.rest;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

/**
 * Level 11: Setup with @BeforeAll.
 *
 * REST Assured integrates with JUnit's lifecycle hooks (study guide
 * section 4.3): a setup method can set the base URI, headers and path
 * resources so the tests don't repeat them. @BeforeAll runs once, before
 * all tests in the class.
 *
 * Implement the @BeforeAll method to set the base URI, then complete the
 * test - it uses a RELATIVE path and relies on the setup for the rest of
 * the URL.
 *
 * Useful command:
 *   mvn test -Dtest=com.revature.rest.TestLevel11
 *
 * Expected result: the test passes (green) - surefire reports
 * Tests run: 1, Failures: 0, Errors: 0.
 */
public class TestLevel11 {

    // ===== Challenge 1: @BeforeAll - one-time setup =====
    // Runs once, before all tests. Set the base URI so the request below
    // has somewhere to go:
    //   RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    @BeforeAll
    static void beforeAll() {
        // TODO: set base uri
    }

    // ===== Challenge 2: happy path =====
    // @BeforeAll has already run, so the base URI is set. Make a request
    // with a RELATIVE path - do NOT repeat the full URL here:
    //   given().when().get("/posts/1").then().statusCode(200);
    @Test
    void getExistingPostReturns200() {
        // TODO: make the happy path request
        throw new RuntimeException("TODO: make the happy path request");
    }
}
