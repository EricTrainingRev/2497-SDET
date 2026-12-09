package com.revature.junit;

import org.junit.jupiter.api.Test;

/**
 * Level 4: Disabling a test with @Disabled.
 *
 * The test below is already written and would pass - it just prints a message.
 * Your task is to stop it from running: add the @Disabled annotation so that
 * when the test suite runs, this test is skipped instead of executed.
 *
 * Steps:
 *   1. Annotate the test method with @Disabled
 *   2. Give it a short explanation string, e.g. @Disabled("explain why")
 *   3. Run the test and confirm it is skipped
 *
 * Useful command:
 *   mvn test -Dtest=TestLevel4
 *
 * Expected result: surefire reports "Tests run: 1, ..., Skipped: 1" and the
 * build succeeds. (Before you add @Disabled, the test runs and prints.)
 *
 * Note: @Disabled is the JUnit 5 annotation; JUnit 4 used @Ignore instead.
 */
public class TestLevel4 {

    @Test
    void testThatShouldBeSkipped() {
        System.out.println("This test ran - it should have been @Disabled.");
    }
}
