package com.revature;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;

public class BasicsTest {

    /*
        To do API testing in your Java Test Suite REST Assured is a great framework to include; it allows you to make
        your http request, extract data from the body, and it has a built-in assertion system that synergizes with
        the reporting done by JUnit. REST Assured comes with the assertion library "Hamcrest", which gives us methods
        to make validations during our tests that leverage plain English to express what they are validating
     */

    @Test
    public void happyPathStatusCode(){
        // this chain makes a get request to the placeholder api and checks the status code returned is 200
        given().when().get("https://jsonplaceholder.typicode.com/posts").then().statusCode(200);
    }

    @Test
    public void happyPathResponseBodyContent(){
        // this chain makes a get request to the placeholder api and checks the status code returned is 200
        given().when().get("https://jsonplaceholder.typicode.com/posts").then().body("$[1].title", equalTo("qui est esse"));
    }

}
