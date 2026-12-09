package com.revature.rest;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

/**
 * Level 10: HTTP status codes - happy path and sad path.
 *
 * The first thing to validate about any HTTP response is its status line
 * (study guide section 2.2): is the HTTP status in the response correct?
 * REST Assured validates it with statusCode(...) inside the then() stage.
 *
 * JSONPlaceholder returns:
 *   200 for existing resources (a collection, a single post, its comments)
 *   404 for a post that does not exist, and for a route that does not exist
 *
 * Complete the four test methods below.
 *
 * Useful command:
 *   mvn test -Dtest=com.revature.rest.TestLevel10
 *
 * Expected result: all four tests pass (green) - surefire reports
 * Tests run: 4, Failures: 0, Errors: 0.
 */
public class TestLevel10 {

    // ===== Challenge 1: Happy path - a collection =====
    // Verify that GET /posts (the whole collection) returns 200.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. Send a GET request to "/posts" using the given/when/then chain
    //   3. Assert the status code is 200 (use statusCode(200))
    //
    // Expected result: the test passes (green).
    @Test
    void getPostsCollectionReturns200() {
        // TODO: implement the collection happy path test
        throw new RuntimeException("TODO: implement the collection happy path test");
    }

    // ===== Challenge 2: Happy path - a nested resource =====
    // Verify that GET /posts/1/comments (the comments of post 1) returns 200.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. Send a GET request to "/posts/1/comments" using the given/when/then chain
    //   3. Assert the status code is 200 (use statusCode(200))
    //
    // Expected result: the test passes (green).
    @Test
    void getPostCommentsReturns200() {
        // TODO: implement the nested resource happy path test
        throw new RuntimeException("TODO: implement the nested resource happy path test");
    }

    // ===== Challenge 3: Sad path - a missing resource =====
    // Verify that GET /posts/999 (a post that does not exist) returns 404.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. Send a GET request to "/posts/999" using the given/when/then chain
    //   3. Assert the status code is 404 (use statusCode(404))
    //
    // Expected result: the test passes (green).
    @Test
    void getMissingPostReturns404() {
        // TODO: implement the missing resource sad path test
        throw new RuntimeException("TODO: implement the missing resource sad path test");
    }

    // ===== Challenge 4: Sad path - a route that does not exist =====
    // Verify that GET /nosuchroute (a route the API does not define) also
    // returns 404 - the server rejects unknown routes the same way it
    // rejects missing resources.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. Send a GET request to "/nosuchroute" using the given/when/then chain
    //   3. Assert the status code is 404 (use statusCode(404))
    //
    // Expected result: the test passes (green).
    @Test
    void getUnknownRouteReturns404() {
        // TODO: implement the unknown route sad path test
        throw new RuntimeException("TODO: implement the unknown route sad path test");
    }
}
