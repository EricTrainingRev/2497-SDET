package com.revature.junit;

import com.revature.Greeter;
import com.revature.NoSlagathorException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/*
    Typically when setting up JUnit tests you want to follow a pattern of Arrange, Act, Assert
    - Arrange: set up your test objects and data
    - Act: call the method/s being tested as part of the test case
    - Assert: validate the expected outcome occurs
 */


public class BuildingTests {

    /*
        It is best practice to reset your test objects between each test. For test objects that do not hold state information
        this can feel like overkill, but it becomes incredibly valuable when you start to incorporate tools like Mockito
        into your test suites
     */

    // storing the test object in a private field of the test class
    private Greeter greeter;

    @BeforeEach
    public void setup(){
        // part of arranging our tests is initializing a test object
        greeter = new Greeter();
    }


    @Test
    public void happyPath(){
        // make sure we also have our test data
        String name = "Sally";
        // perform our actions necessary to run the test
        String result = greeter.greet(name);
        // and then assert on the results
        Assertions.assertEquals("Hello Sally", result);
    }

    @Test
    public void sadPath(){
        // make sure we also have our test data
        String name = "Slagathor";
        // for exception testing we make use of the assertThrows method
        NoSlagathorException exception = Assertions.assertThrows(
                // provide the expected exception
                NoSlagathorException.class,
                // perform the action that should throw the exception
                () -> greeter.greet(name)
        );
        // assuming we reach this point we can validate the exception message is what we expect it to be
        Assertions.assertEquals("Get out of here Slagathor!", exception.getMessage());
    }

    /*
        Rule of thumb: strive to validate a single test objective when possible with your test cases. However, keep in
        mind that your single validation may require multiple assertions. Consider the sad path test above: the test
        is validating one test objective: NoSlagathorException is thrown as expected when the user passes Slagathor
        as the input to the greet method. To properly validate this we must make two assertions:
        - assert the exception is actually thrown
        - assert the text of the exception message is correct

        Always strive to validate one thing in your test cases, but keep in mind that it may require multiple assertions
     */

}
