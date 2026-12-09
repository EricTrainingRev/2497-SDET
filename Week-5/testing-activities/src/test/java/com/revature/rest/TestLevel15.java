package com.revature.rest;

import com.revature.Post;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Level 15: Serializing data with Jackson.
 *
 * With JacksonDatabind on the classpath, REST Assured serializes Java
 * objects into JSON automatically (study guide section 4.4) - no more
 * handwritten JSON strings. The Post class in main is a Java Bean, so no
 * extra configuration is needed:
 *   - a bean passed to .body(...) is serialized into the request JSON
 *   - a JSON response can be deserialized back into a bean with .as(...)
 *
 * Complete the two test methods below.
 *
 * Useful command:
 *   mvn test -Dtest=com.revature.rest.TestLevel15
 *
 * Expected result: both tests pass (green) - surefire reports
 * Tests run: 2, Failures: 0, Errors: 0.
 */
public class TestLevel15 {

    // ===== Challenge 1: serialize a bean into the request body =====
    // Send a Post object as the request body - Jackson turns it into JSON.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. Create a Post bean:
    //        Post post = new Post(1, 0, "foo", "bar");
    //   3. Send a POST to "/posts" with contentType(ContentType.JSON) and
    //      .body(post) in the given() stage - the bean is serialized
    //   4. Assert the status code is 201
    //   5. Assert the response body's "title" field equals "foo" - the
    //      server echoes the serialized body back
    //
    // Expected result: the test passes (green).
    @Test
    void postSerializesBeanIntoJson() {
        // TODO: implement the serialization test
        throw new RuntimeException("TODO: implement the serialization test");
    }

    // ===== Challenge 2: deserialize the response into a bean =====
    // Fetch a post and turn the JSON response back into a Post object.
    //
    // Steps:
    //   1. Set the base URI: RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    //   2. GET "/posts/1" and deserialize the response body into a Post:
    //        Post post = given().when().get("/posts/1").then()
    //                .statusCode(200)
    //                .extract().as(Post.class);
    //   3. Assert post.getId() equals 1 (use assertEquals)
    //   4. Assert post.getTitle() equals
    //      "sunt aut facere repellat provident occaecati excepturi optio reprehenderit"
    //
    // Expected result: the test passes (green).
    @Test
    void getDeserializesJsonIntoBean() {
        // TODO: implement the deserialization test
        throw new RuntimeException("TODO: implement the deserialization test");
    }
}
