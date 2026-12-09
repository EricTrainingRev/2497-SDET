package com.revature.junit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;

/**
 * Level 2: Targeting specific tests with Maven flags.
 *
 * Build three standalone tests that demonstrate the three possible test
 * outcomes: pass, failure, and error. Then run them individually using
 * Maven's -Dtest flag to see how each outcome is reported.
 *
 * Useful commands (run from the project root):
 *   mvn test -Dtest=TestLevel2                          run every test in this class
 *   mvn test -Dtest=TestLevel2#passingTest              run a single test method
 *   mvn test -Dtest=TestLevel2#passingTest+failingTest  run several methods in one class
 *   mvn test -Dtest=TestLevel1,TestLevel2               run tests from multiple classes
 *
 * Expected surefire summary for each command (assuming all challenges are implemented):
 *   mvn test -Dtest=TestLevel2                          Tests run: 3, Failures: 1, Errors: 1  (build fails)
 *   mvn test -Dtest=TestLevel2#passingTest              Tests run: 1, Failures: 0, Errors: 0  (build succeeds)
 *   mvn test -Dtest=TestLevel2#passingTest+failingTest  Tests run: 2, Failures: 1, Errors: 0  (build fails)
 *   mvn test -Dtest=TestLevel1,TestLevel2               Tests run: 5, Failures: 1, Errors: 1  (build fails)
 *
 * Reading the summary: Failures are assertion failures (e.g. AssertionFailedError),
 * Errors are unhandled exceptions thrown by the test.
 */
public class TestLevel2 {

    // ===== Challenge 1: A passing test =====
    // Write a test that passes. It can be as simple as printing a message,
    // or asserting something that is true. It can even be an empty method!
    //
    // Expected result: the test passes (green).
    @Test
    void passingTest() {
        // TODO: implement a passing test
        throw new RuntimeException("TODO: implement a passing test");
    }

    // ===== Challenge 2: A failing test =====
    // Write a test that fails with an assertion failure. The easiest way is
    // to call fail("message") - or assert something that is false.
    //
    // Expected result: the test fails (red) with an AssertionFailedError.
    @Test
    void failingTest() {
        // TODO: implement a failing test
        throw new RuntimeException("TODO: implement a failing test");
    }

    // ===== Challenge 3: An erroring test =====
    // Write a test that errors out with an unhandled exception. For example,
    // throw new RuntimeException("...") or divide an int by zero.
    //
    // Expected result: the test errors (red) with the exception you threw.
    @Test
    void erroringTest() {
        // TODO: implement an erroring test
        throw new RuntimeException("TODO: implement an erroring test");
    }
}
