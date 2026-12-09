package com.revature.junit;

import com.revature.GreetingService;
import com.revature.NameRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Level 7: Mockito - mocks, stubs and verification.
 *
 * GreetingService depends on a NameRepository. In a unit test we do not
 * want a real repository - we want a mock: a stand-in that can be stubbed
 * to return predefined results and that records how it was used.
 *
 * This level covers the study guide's Mockito section:
 *   - creating a mock with Mockito.mock (section 5.2)
 *   - stubbing methods with when(...).thenReturn(...) (section 5.3)
 *   - verifying method calls with verify(...) (section 5.4)
 *
 * Complete the five challenges below.
 *
 * Useful command:
 *   mvn test -Dtest=TestLevel7
 *
 * Expected result: all five challenges pass (green).
 */
public class TestLevel7 {

    private NameRepository repository;
    private GreetingService service;

    // ===== Challenge 1: create the mock and the service =====
    // A mock is a stand-in object that can be stubbed to return predefined
    // results and that records how it was used. Create the mock and inject
    // it into the service under test, exactly like the study guide's
    // example (section 5.2):
    //
    //   repository = Mockito.mock(NameRepository.class);
    //   service = new GreetingService(repository);
    //
    // Expected result: both fields are initialized before every test.
    @BeforeEach
    void setup() {
        // TODO: implement the setup
        throw new RuntimeException("TODO: implement the setup");
    }

    // ===== Challenge 2: stub a return value =====
    // Stub the repository so that findGreeting("Alice") returns
    // "Hello, Alice!". The real repository method is never invoked - the
    // stub dictates the result (section 5.3).
    //
    // Steps:
    //   1. Stub: Mockito.when(repository.findGreeting("Alice"))
    //            .thenReturn("Hello, Alice!")
    //   2. Call service.greet("Alice") and store the returned String
    //   3. Assert the result equals "Hello, Alice!"
    //
    // Expected result: the test passes (green).
    @Test
    void greetUsesStubbedGreeting() {
        // TODO: implement the stubbing test
        throw new RuntimeException("TODO: implement the stubbing test");
    }

    // ===== Challenge 3: stubs are argument-sensitive =====
    // A stub only answers for the exact arguments it was configured with.
    // Call the method with different arguments and Mockito returns the
    // default value for the return type (null for String) - not your stub.
    //
    // Steps:
    //   1. Stub findGreeting("Alice") to return "Hello, Alice!"
    //   2. Call service.greet("Bob") - "Bob" is NOT stubbed, so the
    //      repository returns null and the service falls back to its
    //      default greeting
    //   3. Assert the result equals "Hello, Bob!"
    //
    // Expected result: the test passes (green).
    @Test
    void greetFallsBackForUnstubbedName() {
        // TODO: implement the argument-sensitivity test
        throw new RuntimeException("TODO: implement the argument-sensitivity test");
    }

    // ===== Challenge 4: fallback when the repository returns null =====
    // GreetingService falls back to "Hello, <name>!" when the repository
    // has no greeting for the name. Stub the repository to return null and
    // confirm the fallback.
    //
    // Steps:
    //   1. Stub findGreeting("Alice") to return null
    //   2. Call service.greet("Alice") and store the returned String
    //   3. Assert the result equals "Hello, Alice!"
    //
    // Expected result: the test passes (green).
    @Test
    void greetFallsBackWhenRepositoryReturnsNull() {
        // TODO: implement the null-fallback test
        throw new RuntimeException("TODO: implement the null-fallback test");
    }

    // ===== Challenge 5: verify method calls =====
    // Verifying checks the path to the result: how many times a method was
    // called, and with what arguments (section 5.4).
    //
    // Steps:
    //   1. Stub findGreeting("Alice") to return "Hello, Alice!"
    //   2. Call service.greet("Alice") twice
    //   3. Verify the repository was consulted exactly twice:
    //      Mockito.verify(repository, Mockito.times(2)).findGreeting("Alice")
    //   4. Also verify it was called at least once (Mockito.atLeast(1)) and
    //      at most twice (Mockito.atMost(2))
    //
    // Expected result: the test passes (green).
    @Test
    void verifyRepositoryCalledTwice() {
        // TODO: implement the verification test
        throw new RuntimeException("TODO: implement the verification test");
    }
}
