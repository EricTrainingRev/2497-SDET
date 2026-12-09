package com.revature.junit;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Level 3: The four lifecycle methods.
 *
 * Implement @BeforeAll, @AfterAll, @BeforeEach and @AfterEach. Every one of
 * them must increment the static count by exactly 1. Then, in each of the
 * three ordered tests, assert the correct value of count at that moment.
 *
 * The lifecycle order is:
 *   @BeforeAll (once) -> [ @BeforeEach -> test -> @AfterEach ] for each test
 *                      -> @AfterAll (once)
 *
 * This class pins test order with @TestMethodOrder so the count is
 * deterministic.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestLevel3 {

    private static int count = 0;

    // ===== Challenges: implement the four lifecycle methods =====
    // Each one must increment count by exactly 1 (count++).

    @BeforeAll
    static void beforeAll() {
        // TODO: count++ (runs once, before all tests)
    }

    @AfterAll
    static void afterAll() {
        // TODO: count++ (runs once, after all tests - no test will see it)
    }

    @BeforeEach
    void beforeEach() {
        // TODO: count++ (runs before every test)
    }

    @AfterEach
    void afterEach() {
        // TODO: count++ (runs after every test)
    }

    // ===== Test 1 =====
    // @BeforeAll and this test's @BeforeEach have both already run.
    // Assert the current value of count.
    @Test
    @Order(1)
    void firstTest() {
        // TODO: assertEquals(<value>, count);
        throw new RuntimeException("TODO: assert count in the first test");
    }

    // ===== Test 2 =====
    // This test's @BeforeEach has run, plus the @AfterEach of the previous test.
    // Assert the current value of count.
    @Test
    @Order(2)
    void secondTest() {
        // TODO: assertEquals(<value>, count);
        throw new RuntimeException("TODO: assert count in the second test");
    }

    // ===== Test 3 =====
    // Same pattern as the second test. Assert the current value of count.
    @Test
    @Order(3)
    void thirdTest() {
        // TODO: assertEquals(<value>, count);
        throw new RuntimeException("TODO: assert count in the third test");
    }
}
