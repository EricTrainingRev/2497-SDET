package com.revature;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

public class BasicsTest {

    /*
        To do API testing in your Java Test Suite REST Assured is a great framework to include; it allows you to make
        your http request, extract data from the body, and it has a built-in assertion system that synergizes with
        the reporting done by JUnit. REST Assured comes with the assertion library "Hamcrest", which gives us methods
        to make validations during our tests that leverage plain English to express what they are validating
     */

    private static String posts;
    private static String cookie;

    @BeforeAll
    public static void setup(){
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        posts = "/posts";
    }

    @BeforeEach
    public void setupEach(){
        // here is where I would generate a session token for each test
        extractCookie();
    }

    @Test
    public void happyPathStatusCode(){
        // this chain makes a get request to the placeholder api and checks the status code returned is 200
        given().when().get(posts).then().statusCode(200);
    }

    @Test
    public void happyPathResponseBodyContent(){
        // this chain makes a get request to the placeholder api and checks the status code returned is 200
        given().when().get(posts).then().body("$[1].title", equalTo("qui est esse"));
    }

    @Test
    public void happyPathSendRequestData(){
        // with Jackson as a dependency we can have REST Assured turn our object into JSON for us
        Post postContent = new Post(1, "Post Title", "Post body");
        // we COULD make our own json, but this would be very difficult and tedious to manage over a large test suite
        // String jsonPostContent = "{\"id\":1,\"title\":\"Post Title\",\"body\":\"Post body\"}";
        // Note we add the contentType to this request: most web servers will require an indicator of the content type,
        // or they will behave in unexpected ways
        Post createdPost =  given().contentType(ContentType.JSON).body(postContent)
        .when().post(posts)
        .then().statusCode(201).extract().as(Post.class);
        // the extract().as(Post.class) above converts the response body into a Post object. Once we have it we can
        // continue to utilize the data for our test scripts
        System.out.println(createdPost);
    }


    /*
        the chain of method calls:

        RestAssured.given() -> then is statically called and returns a RequestSpecification object
        rs.when() -> this returns a RequestSpecification again: it is useful for providing a cue to the developer
                     that the code is transitioning from setup (arrange) to action (act)
        rs.get() -> this is called from your RequestSpecification, it can be called from either "given" or "when" since
                    both return a RequestSpecification. The returned value from this, whatever http method you choose,
                    is a Response object

       response.then() -> this is how you get access to the ValidatableResponse, which is the object that allows you
                           to validate the data of the response

       response.body().as(Class.class) -> with Jackson in your dependencies this allows you to extract the body of the
                                          request and serialize it as a Java object. Do this if you want to manually
                                          perform validation (think through the Assertions class) instead of going
                                          through the ValidatableResponse

      ValidatableResponse.statusCode() -> The ValidatableResponse provides access to a myriad of validation options. You
                                          can check the various parts of the response to make sure they meet the requirements
                                          of your application

     */

    @Test
    public void happyPathIndividualParts(){

        Post postContent = new Post(1, "Post Title", "Post body");

        RequestSpecification requestSpecification = given(); //.contentType(ContentType.JSON).body(postContent);
        requestSpecification.contentType(ContentType.JSON);
        requestSpecification.body(postContent);

        Response response = requestSpecification.post(posts);
        var createdPost = response.body().as(Post.class);

        ValidatableResponse vr = response.then();
        vr.statusCode(201);
        vr.body("$.title", equalTo("Post Title"));
        vr.body("$.id", equalTo(101));

        System.out.println(createdPost);

    }


//    @Disabled("example of how to add session cookie data for Planetarium tests")
    @Test
    public void addCookie(){
        RestAssured.baseURI = "http://localhost:8080";
        given().cookie("JSESSIONID", cookie)
        .when().get("/planetarium/user/1/planet")
        .then().statusCode(200);

    }

    // this helper method can be used to extract a login cookie for further reuse. I recommend replacing the hard
    // coded String JSON with a credentials or user object and let Jackson handle serialization for you
    public static void extractCookie(){
        RestAssured.baseURI = "http://localhost:8080";
        String loginBody = "{\"username\":\"Batman\",\"password\":\"Iamthenight1939\"}";
        var cookies = given().body(loginBody).when().post("/login").cookies();
        System.out.println(cookies.get("JSESSIONID"));
        cookie = cookies.get("JSESSIONID");
    }

}
