package com.revature.junit;

/**
 * Level 6: Test suites (JUnit Platform Suite API).
 *
 * A suite groups test classes so they can be executed together. JUnit 5
 * uses the @Suite annotation plus a selector such as @SelectClasses:
 *
 *   @Suite
 *   @SelectClasses({ TestSuiteOne.class, TestSuiteTwo.class })
 *   public class TestSuite { }
 *
 * The names in the example are placeholders - the name you give the suite
 * class matters, as explained below.
 *
 * Your task is to turn this empty class into a suite that runs the green
 * test classes from the earlier levels.
 *
 * Steps:
 *   1. Annotate this class with @Suite
 *   2. Annotate it with @SelectClasses, listing TestLevel1, TestLevel3,
 *      TestLevel4 and TestLevel5
 *   3. Run the suite and confirm every selected test executes
 *
 * Useful commands (run from the project root):
 *   mvn test -Dtest=Level6                   run the suite (members run once, through the suite)
 *   mvn test -Dtest=Level6,TestLevel1        TestLevel1's tests run TWICE - once directly, once via the suite
 *   mvn test                                 members run once each, directly; the suite itself is not picked up
 *
 * The double execution in the second command is the warning from the study
 * guide (section 4.2): JUnit makes no attempt to deduplicate a class that is
 * both selected directly and selected by a suite. Run the suite or the
 * members, not both.
 *
 * Why is this class named Level6 and not TestLevel6? Surefire's default
 * scan picks up classes matching Test*, *Test, *Tests or *TestCase. A suite
 * that is also matched at the top level would run its members twice on
 * every plain `mvn test`. Dropping the Test prefix keeps the suite out of
 * the default scan.
 *
 * TestLevel2 is intentionally left out of the suite: it contains failing and
 * erroring tests meant to be run individually with -Dtest (Level 2).
 *
 * Expected result: with the annotations in place, the suite runs every test
 * in the selected classes - surefire reports Tests run: 14, Skipped: 1
 * (2 + 3 + 1 + 8 invocations; TestLevel4's test is skipped) and the build
 * succeeds.
 */
public class Level6 {

    // ===== Challenge: build the suite =====
    // Add the @Suite and @SelectClasses annotations to this class.
    //
    // Before you add them, running the suite reports "No tests were
    // executed" - that is expected; the annotations are what make this
    // class a suite.
    //
    // Expected result: the suite runs every test in the selected classes
    // and the build succeeds (green).
}
