package com.revature.rest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

/**
 * Level 14: Full CRUD - POST, PUT and DELETE with a JSON body.
 *
 * So far the requests have only read data. This level sends data: the
 * request setup (study guide section 4.2) adds a content type and a JSON
 * body to the given() stage:
 *   given()
 *       .contentType(ContentType.JSON)
 *       .body(requestBody)
 *       .when()
 *       .post("/posts")
 *
 * JSONPlaceholder behaves like a real API for these verbs:
 *   POST   /posts    -> 201, echoes the body back with a new id (101)
 *   PUT    /posts/1  -> 200, echoes the updated post back
 *   DELETE /posts/1  -> 200, empty body
 *
 * Complete the three test methods below.
 *
 * Useful command:
 *   mvn test -Dtest=com.revature.rest.TestLevel14
 *
 * Expected result: all three tests pass (green) - surefire reports
 * Tests run: 3, Failures: 0, Errors: 0.
 */
public class TestLevel14 {

    // ===== Challenge 1: POST - create a resource =====
    // Create a new post and verify the response.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. Build the request body as a String:
    //        String requestBody = "{ \"title\": \"foo\", \"body\": \"bar\", \"userId\": 1 }";
    //   3. Send a POST to "/posts" with contentType(ContentType.JSON) and
    //      .body(requestBody) in the given() stage
    //   4. Assert the status code is 201 (created)
    //   5. Assert the response body's "title" field equals "foo" - the
    //      server echoes the body back
    //
    // Expected result: the test passes (green).
    @Test
    void postCreatesNewPost() {
        // TODO: implement the POST test
        throw new RuntimeException("TODO: implement the POST test");
    }

    // ===== Challenge 2: PUT - update a resource =====
    // Update post 1 and verify the response.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. Build the request body as a String:
    //        String requestBody = "{ \"id\": 1, \"title\": \"updated\", \"body\": \"bar\", \"userId\": 1 }";
    //   3. Send a PUT to "/posts/1" with contentType(ContentType.JSON) and
    //      .body(requestBody) in the given() stage
    //   4. Assert the status code is 200
    //   5. Assert the response body's "title" field equals "updated" - the
    //      server echoes the updated post back
    //
    // Expected result: the test passes (green).
    @Test
    void putUpdatesExistingPost() {
        // TODO: implement the PUT test
        throw new RuntimeException("TODO: implement the PUT test");
    }

    // ===== Challenge 3: DELETE - remove a resource =====
    // Delete post 1 and verify the response.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. Send a DELETE to "/posts/1" using the given/when/then chain
    //   3. Assert the status code is 200
    //
    // Expected result: the test passes (green).
    @Test
    void deleteRemovesPost() {
        // TODO: implement the DELETE test
        throw new RuntimeException("TODO: implement the DELETE test");
    }
}
