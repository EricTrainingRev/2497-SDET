package com.revature.junit;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Level 5: Parameterized tests (JUnit 5 @ParameterizedTest).
 *
 * A parameterized test runs the same test method multiple times with
 * different data. The data comes from a "source" annotation:
 *   @ValueSource  - a single argument from simple values
 *   @CsvSource    - multiple arguments from comma-separated rows
 *   @MethodSource - arguments from a static factory method
 *
 * Complete the four test methods below.
 *
 * Useful command:
 *   mvn test -Dtest=TestLevel5
 *
 * Expected result: all four parameterized tests pass (green). Each row of
 * data is a separate invocation, so surefire reports Tests run: 8
 * (3 + 2 + 2 + 1 invocations across the four methods).
 */
public class TestLevel5 {

    // ===== Challenge 1: @ValueSource =====
    // @ValueSource feeds a single argument from a list of simple values.
    // The test runs once per value.
    //
    // Steps:
    //   1. Create a new Greeter instance
    //   2. Call greet(name) and store the returned String
    //   3. Assert that the result equals "Hello, " + name + "!"
    //      (the expected value is computed from the argument)
    //
    // Expected result: the test runs 3 times (Alice, Bob, Charlie) and
    // every invocation passes.
    @ParameterizedTest
    @ValueSource(strings = {"Alice", "Bob", "Charlie"})
    void greeterGreetsAnyName(String name) {
        // TODO: implement the @ValueSource test
        throw new RuntimeException("TODO: implement the @ValueSource test");
    }

    // ===== Challenge 2: @CsvSource =====
    // @CsvSource keeps multi-column, inline tabular data readable. Each
    // string is one row; comma-separated columns map left-to-right onto the
    // method's parameters.
    //
    // Note the single quotes: the greeting contains a comma, so the value
    // must be quoted to keep the columns from splitting.
    //
    // Steps:
    //   1. Create a new Greeter instance
    //   2. Call greet(name) and store the returned String
    //   3. Assert that the result equals the expected column
    //
    // Expected result: the test runs once per row and every invocation passes.
    @ParameterizedTest
    @CsvSource({
        "'Alice', 'Hello, Alice!'",
        "'Bob', 'Hello, Bob!'"
    })
    void greeterGreetsWithExpectedGreeting(String name, String expected) {
        // TODO: implement the @CsvSource test
        throw new RuntimeException("TODO: implement the @CsvSource test");
    }

    // ===== Challenge 3: @MethodSource =====
    // @MethodSource points at a static factory method that returns the data
    // as a Stream of Arguments. This is the closest modern analog to JUnit 4's
    // @Parameters.
    //
    // Steps:
    //   1. Create a new Greeter instance
    //   2. Call greet(name) and store the returned String
    //   3. Assert that the result equals the expected argument
    //
    // The factory method greetingProvider() is already written below - do not
    // modify it.
    //
    // Expected result: the test runs once per Arguments pair and every
    // invocation passes.
    @ParameterizedTest
    @MethodSource("greetingProvider")
    void greeterGreetsFromMethodSource(String name, String expected) {
        // TODO: implement the @MethodSource test
        throw new RuntimeException("TODO: implement the @MethodSource test");
    }

    // ===== Challenge 4: Parameterized sad path =====
    // Parameterized tests work for sad paths too. Combine @CsvSource with
    // assertThrows to verify that Greeter refuses to greet Slagathor - and
    // that the exception carries the right message.
    //
    // Steps:
    //   1. Create a new Greeter instance
    //   2. Assert that calling greet(name) throws a NoSlagathorAllowed
    //      exception (use assertThrows) and save the exception
    //   3. Assert that the exception's message equals the expected column
    //
    // Expected result: the test runs once per row and every invocation passes.
    @ParameterizedTest
    @CsvSource("'Slagathor', 'Slagathor is not allowed!'")
    void greeterRefusesSlagathor(String name, String expectedMessage) {
        // TODO: implement the parameterized sad path test
        throw new RuntimeException("TODO: implement the parameterized sad path test");
    }

    // Factory method for Challenge 3 - do not modify.
    static Stream<Arguments> greetingProvider() {
        return Stream.of(
                Arguments.of("Charlie", "Hello, Charlie!"),
                Arguments.of("Diana", "Hello, Diana!")
        );
    }
}
