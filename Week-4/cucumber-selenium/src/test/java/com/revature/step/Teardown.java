package com.revature.step;

import io.cucumber.java.AfterAll;

import static com.revature.TestRunner.*;

public class Teardown {

    @AfterAll
    public static void teardown(){
        if(driver != null){
            driver.quit();
        }
    }

}
