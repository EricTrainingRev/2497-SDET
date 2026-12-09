package com.revature.junit;

import com.revature.GreetingService;
import com.revature.NameRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Level 8: Mockito annotations, stubbing exceptions and spies.
 *
 * This level completes the study guide's Mockito section:
 *   - @Mock / @InjectMocks / @ExtendWith(MockitoExtension.class) (sections 5.2 and 5.4)
 *   - stubbing exceptions with thenThrow (section 5.3)
 *   - spies: real methods run when not stubbed, but spies can also be
 *     stubbed and verified (section 5.2)
 *
 * Complete the five challenges below.
 *
 * Useful command:
 *   mvn test -Dtest=TestLevel8
 *
 * Expected result: all five challenges pass (green).
 */
public class TestLevel8 {

    // Annotate these two fields in Challenge 1.
    private NameRepository repository;
    private GreetingService service;

    // ===== Challenge 1: @Mock, @InjectMocks and @ExtendWith =====
    // Mockito can initialize mocks with annotations instead of a manual
    // setup method. The study guide's tip (section 5.4): annotate the test
    // class with @ExtendWith(MockitoExtension.class) and the fields with
    // @Mock / @InjectMocks, and the mocks are created automatically.
    //
    // Steps:
    //   1. Annotate this class with @ExtendWith(MockitoExtension.class)
    //   2. Annotate the repository field with @Mock
    //   3. Annotate the service field with @InjectMocks - Mockito injects
    //      the mock repository into it (constructor injection first)
    //   4. Stub: Mockito.when(repository.findGreeting("Alice"))
    //            .thenReturn("Hello, Alice!")
    //   5. Call service.greet("Alice") and assert the result equals
    //      "Hello, Alice!"
    //
    // Expected result: the test passes (green) - no manual setup needed.
    @Test
    void annotatedMocksAreInjected() {
        // TODO: implement the annotations test
        throw new RuntimeException("TODO: implement the annotations test");
    }

    // ===== Challenge 2: stubbing exceptions with thenThrow =====
    // A stub can throw instead of returning - swap thenReturn for thenThrow
    // (section 5.3).
    //
    // Steps:
    //   1. Stub: Mockito.when(repository.findGreeting("Alice"))
    //            .thenThrow(new RuntimeException("Repository is down!"))
    //   2. Assert that service.greet("Alice") throws a RuntimeException
    //      (use assertThrows)
    //
    // Expected result: the test passes (green).
    @Test
    void stubbedExceptionPropagates() {
        // TODO: implement the thenThrow test
        throw new RuntimeException("TODO: implement the thenThrow test");
    }

    // ===== Challenge 3: a spy calls real methods =====
    // A spy is a partially mocked object: it supports stubbing and
    // verification like a mock, but when a method is NOT stubbed it calls
    // the real method (section 5.2's table).
    //
    // Steps:
    //   1. Create a spy: Greeter greeter = Mockito.spy(new Greeter());
    //   2. Call greeter.greet("Alice") WITHOUT stubbing anything - the real
    //      method runs
    //   3. Assert the result equals "Hello, Alice!"
    //
    // Expected result: the test passes (green).
    @Test
    void spyCallsRealMethodWhenNotStubbed() {
        // TODO: implement the spy test
        throw new RuntimeException("TODO: implement the spy test");
    }

    // ===== Challenge 4: a spy can be stubbed =====
    // Like a mock, a spy can be stubbed - the stub overrides the real
    // method's result.
    //
    // Steps:
    //   1. Create a spy: Greeter greeter = Mockito.spy(new Greeter());
    //   2. Stub: Mockito.when(greeter.greet("Alice"))
    //            .thenReturn("Hi Alice!")
    //      (For a spy, the real method runs while the stub is being set up,
    //      but afterwards the stub's value is returned instead.)
    //   3. Call greeter.greet("Alice") and assert the result equals
    //      "Hi Alice!"
    //
    // Expected result: the test passes (green).
    @Test
    void spyCanBeStubbed() {
        // TODO: implement the spy stubbing test
        throw new RuntimeException("TODO: implement the spy stubbing test");
    }

    // ===== Challenge 5: a spy verifies calls =====
    // Like a mock, a spy records how it was used and can be verified
    // (section 5.2's table).
    //
    // Steps:
    //   1. Create a spy: Greeter greeter = Mockito.spy(new Greeter());
    //   2. Call greeter.greet("Alice") twice
    //   3. Verify the spy's greet method was called exactly twice with
    //      "Alice": Mockito.verify(greeter, Mockito.times(2)).greet("Alice")
    //
    // Expected result: the test passes (green).
    @Test
    void spyVerifiesCalls() {
        // TODO: implement the spy verification test
        throw new RuntimeException("TODO: implement the spy verification test");
    }
}
