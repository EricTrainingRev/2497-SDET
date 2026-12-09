package com.revature.junit;

import com.revature.Greeter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

public class ParameterizingTests {

    /*
        When you need to make multiple happy/sad path tests that perform the same actions but change the inputs you
        should parameterize your tests. JUnit has built in tools for assisting with this process
     */

    private Greeter greeter;

    @BeforeEach
    public void setup(){
        greeter = new Greeter();
    }

    @ParameterizedTest
    @CsvFileSource(resources = {"/test-data/names.csv"}, numLinesToSkip = 1)
//    @CsvSource({
//            "1,Billy,Hello Billy",
//            "2,Sally,Hello Sally"
//    })
    // I recommend matching the column names with your parameter names, but the names do not need to match. What does
    // need to match is the order the parameters are declared in: they must match your csv
    public void parameterizedTest(int argOne, String argTwo, String argThree){
        System.out.println("Test run " + argOne);
        String result = greeter.greet(argTwo);
        Assertions.assertEquals(argThree, result);
    }
}
