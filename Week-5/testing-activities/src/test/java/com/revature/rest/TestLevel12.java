package com.revature.rest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Level 12: The Response object.
 *
 * A REST Assured request involves three objects (study guide section 4.2):
 *   RequestSpecification - request setup and making the request (given())
 *   Response             - the details of the response (when())
 *   ResponseValidation   - access to the validation features (then())
 *
 * The request can be broken down into its three stages:
 *   RequestSpecification request = given();
 *   Response response = request.when().get("/posts/1");
 *   response.then().statusCode(200);
 *
 * The Response object also lets you EXTRACT data from the response body
 * (response.path("field")) - the real use case is feeding that data into
 * the next request.
 *
 * Complete the two challenges below.
 *
 * Useful command:
 *   mvn test -Dtest=com.revature.rest.TestLevel12
 *
 * Expected result: both tests pass (green) - surefire reports
 * Tests run: 2, Failures: 0, Errors: 0.
 */
public class TestLevel12 {

    // ===== Challenge 1: capture the Response and extract a value =====
    // Break the request into its three stages and pull a field out of the
    // response body.
    //
    // Steps:
    //   1. Build the request: RequestSpecification request = given();
    //   2. Execute it and capture the Response:
    //        Response response = request.when().get("/posts/1");
    //   3. Validate the status code via the response:
    //        response.then().statusCode(200);
    //   4. Extract the "id" field from the response body:
    //        int id = response.path("id");
    //   5. Assert that id equals 1 (use assertEquals)
    //
    // Expected result: the test passes (green).
    @Test
    void extractIdFromResponse() {
        // TODO: build the request, execute it, validate and extract
        throw new RuntimeException("TODO: implement the three-stage request");
    }

    // ===== Challenge 2: use an extracted value in the next request =====
    // The real use case for extraction: data from one response flows into
    // the next request. GET /posts/1 returns a "userId" field - use it to
    // fetch that user.
    //
    // Steps:
    //   1. Capture the post response:
    //        Response postResponse = given().when().get("/posts/1");
    //   2. Extract the "userId" field:
    //        int userId = postResponse.path("userId");
    //   3. Use it in the next request:
    //        given().when().get("/users/" + userId).then().statusCode(200);
    //
    // Expected result: the test passes (green) - the user exists, so the
    // follow-up request returns 200.
    @Test
    void useExtractedValueInNextRequest() {
        // TODO: extract userId from the post, then fetch the user
        throw new RuntimeException("TODO: implement the follow-up request");
    }
}
