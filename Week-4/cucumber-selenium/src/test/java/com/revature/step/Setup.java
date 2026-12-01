package com.revature.step;

import com.revature.pom.WikiHome;
import io.cucumber.java.BeforeAll;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static com.revature.TestRunner.*;

public class Setup {

    @BeforeAll
    public static void setup(){
        driver = new ChromeDriver();
        wikiHome = new WikiHome(driver);
        // your implicit wait setting tells Selenium how long to wait for an element to be discovered before throwing an exception
        // it is worth always setting an implicit wait time; keep it short
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }

}
