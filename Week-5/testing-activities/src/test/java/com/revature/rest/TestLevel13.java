package com.revature.rest;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasSize;

/**
 * Level 13: Hamcrest matchers and headers.
 *
 * REST Assured uses Hamcrest matchers for complex assertions on response
 * data (study guide section 4.1): equalTo for exact values, hasSize for
 * list lengths, hasItem for list membership. It also validates the
 * response headers (section 2.2: are the correct headers returned?).
 *
 * The endpoint GET /comments?postId=1 returns the 5 comments of post 1.
 * Each comment has postId, id, name, email and body fields.
 *
 * Complete the four test methods below.
 *
 * Useful command:
 *   mvn test -Dtest=com.revature.rest.TestLevel13
 *
 * Expected result: all four tests pass (green) - surefire reports
 * Tests run: 4, Failures: 0, Errors: 0.
 */
public class TestLevel13 {

    // ===== Challenge 1: list size with hasSize =====
    // Verify the comments list has exactly 5 entries.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. GET "/comments?postId=1" using the given/when/then chain
    //   3. Assert the response body's list has 5 elements:
    //        .body("", hasSize(5))
    //      (an empty path "" refers to the whole JSON array)
    //
    // Expected result: the test passes (green).
    @Test
    void commentsListHasFiveEntries() {
        // TODO: implement the hasSize test
        throw new RuntimeException("TODO: implement the hasSize test");
    }

    // ===== Challenge 2: list membership with hasItem =====
    // Verify the comments list contains a specific email address.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. GET "/comments?postId=1" using the given/when/then chain
    //   3. Assert the "email" field of the list contains
    //      "Eliseo@gardner.biz" (the first comment's email):
    //        .body("email", hasItem("Eliseo@gardner.biz"))
    //
    // Expected result: the test passes (green).
    @Test
    void commentsListContainsExpectedEmail() {
        // TODO: implement the hasItem test
        throw new RuntimeException("TODO: implement the hasItem test");
    }

    // ===== Challenge 3: a specific element with equalTo =====
    // Verify the FIRST comment in the list has the expected name.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. GET "/comments?postId=1" using the given/when/then chain
    //   3. Assert the first element's "name" field equals
    //      "id labore ex et quam laborum":
    //        .body("[0].name", equalTo("id labore ex et quam laborum"))
    //      ([0] selects the first element of the array)
    //
    // Expected result: the test passes (green).
    @Test
    void firstCommentHasExpectedName() {
        // TODO: implement the specific element test
        throw new RuntimeException("TODO: implement the specific element test");
    }

    // ===== Challenge 4: response headers =====
    // Verify the response's Content-Type header is JSON.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. GET "/comments?postId=1" using the given/when/then chain
    //   3. Assert the "Content-Type" header equals
    //      "application/json; charset=utf-8":
    //        .header("Content-Type", equalTo("application/json; charset=utf-8"))
    //
    // Expected result: the test passes (green).
    @Test
    void responseHasJsonContentType() {
        // TODO: implement the header test
        throw new RuntimeException("TODO: implement the header test");
    }
}
