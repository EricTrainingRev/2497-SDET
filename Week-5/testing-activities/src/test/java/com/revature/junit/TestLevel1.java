package com.revature.junit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Level 1: Happy path and sad path tests for the Greeter class.
 *
 * Complete the two test methods below.
 */
public class TestLevel1 {

    // ===== Challenge 1: Happy path =====
    // Verify that Greeter.greet() returns a greeting for a normal name.
    //
    // Steps:
    //   1. Create a new Greeter instance
    //   2. Call greet("Alice") and store the returned String
    //   3. Assert that the result equals "Hello, Alice!" (use assertEquals)
    //
    // Expected result: the test passes (green).
    @Test
    void greeterReturnsHelloWithName() {
        // TODO: implement the happy path test
        throw new RuntimeException("TODO: implement the happy path test");
    }

    // ===== Challenge 2: Sad path =====
    // Verify that Greeter.greet() refuses to greet Slagathor.
    //
    // Steps:
    //   1. Create a new Greeter instance
    //   2. Assert that calling greet("Slagathor") throws a
    //      NoSlagathorAllowed exception (use assertThrows)
    //
    // Expected result: the test passes (green).
    @Test
    void greeterThrowsNoSlagathorAllowedForSlagathor() {
        // TODO: implement the sad path test
        throw new RuntimeException("TODO: implement the sad path test");
    }
}
