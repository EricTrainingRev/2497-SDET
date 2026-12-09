package com.revature.rest;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

/**
 * Level 9: Happy path and sad path tests for the JSONPlaceholder API.
 *
 * REST Assured follows a given/when/then pattern for setup, execution and
 * validation (study guide section 4.2):
 *   given()  - build the request (content type, headers, body, ...)
 *   when()   - execute the request
 *   then()   - validate the response (status code, body, headers)
 *
 * Complete the two test methods below.
 *
 * Useful command:
 *   mvn test -Dtest=com.revature.rest.TestLevel9
 *
 * (This is the first REST Assured level, numbered 9 to continue after the
 * junit levels 1-8 and to avoid clashing with the junit TestLevel1 class.)
 *
 * Expected result: both tests pass (green) - surefire reports
 * Tests run: 2, Failures: 0, Errors: 0.
 */
public class TestLevel9 {

    // ===== Challenge 1: Happy path =====
    // Verify that a GET request for an existing post returns a 200 status
    // and the expected title.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. Send a GET request to "/posts/1" using the given/when/then chain:
    //        given().when().get("/posts/1").then()
    //   3. Assert the status code is 200 (use statusCode(200))
    //   4. Assert the response body's "title" field equals
    //      "sunt aut facere repellat provident occaecati excepturi optio reprehenderit"
    //      (use .body("title", equalTo("...")))
    //
    // Expected result: the test passes (green).
    @Test
    void getExistingPostReturns200() {
        // TODO: implement the happy path test
        throw new RuntimeException("TODO: implement the happy path test");
    }

    // ===== Challenge 2: Sad path =====
    // Verify that a GET request for a post that does not exist returns a
    // 404 status.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. Send a GET request to "/posts/999" using the given/when/then chain
    //   3. Assert the status code is 404 (use statusCode(404))
    //
    // Expected result: the test passes (green).
    @Test
    void getMissingPostReturns404() {
        // TODO: implement the sad path test
        throw new RuntimeException("TODO: implement the sad path test");
    }
}
