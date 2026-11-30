package com.revature;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SeleniumExample {

    public static void main(String[] args) throws InterruptedException{
        /*
            Selenium WebDriver is a tool for writing code to automate actions in the browser. In previous version of
            Selenium (pre version 4.X) you had to manually download the correct driver for your browser version and then
            tell Selenium where that driver exists so it can leverage it to automate actions in the browser. In version
            4 of Selenium they added code to automate this, so we no longer need to manually download the driver, which
            also required figuring out which version of your browser you are using, and typically required you to turn
            off manual updates for your browser to prevent auto updates from breaking your scripts.
         */

        WebDriver driver = null;
        try{
            // you simply implement the specific browser driver you want to use
            ChromeOptions options = new ChromeOptions();
//            options.addArguments("user-data-dir=/path/to/user/directory");
            options.addArguments("--start-maximized");
            driver = new ChromeDriver(options);
            /*
                It is considered a code smell to use Thread.sleep or any similar functionality to pause your automation
                with Selenium. This is included here purely for demonstration purposes. Do not do this in your code
             */
//            Thread.sleep(2000);
            // first step is to open the web page you want to interact with
            driver.get("https://www.wikipedia.org/");
            // second step is to locate the element/s you want to interact with
            /*
                The driver has a findElement method that tells Selenium to locate an element based on the locator strategy
                you provide. The locator strategy is determined by the "By" object you provide. There are 8 strategies
                Selenium can use:
                - class name
                - css selector (this is a good fallback when id can not be used. Note that the other selectors minus xpath
                                are really just convenience methods for targeting an element via a specific CSS selector)
                - id (prioritize using this selector when you can)
                - name
                - link text
                - partial link text
                - tag name
                - xpath
             */
            WebElement englishLink = driver.findElement(By.id("js-link-box-en"));
            /*
                Once you have successfully located an element you can view its state along with performing actions on
                the element.
             */
            String englishText = englishLink.getText();
            System.out.println(englishText);
            // this tells Selenium to click the element. Note this will trigger the click event on the element, but it
            // will not simulate the user moving to the element with their mouse and clicking on it
            englishLink.click();
            // this gets the title of the page and stores it in a String variable
            String pageTitle = driver.getTitle();
            // here we see Selenium has moved to our new page
            System.out.println(pageTitle);
        } finally {
            if(driver != null){
                /*
                    Always make sure to quit out of the driver when you are done with it. The driver software is not
                    part of the JDK or even the Selenium library, so unless we tell it to quit manually it will continue
                    to run in the background. Run your script 5 times without quitting the software, and you will have
                    5 instances of the driver running in the background consuming your system resources without doing
                    anything useful. The driver code does not implement the AutoCloseable interface, so we can't use
                    the try with resources syntax. Try-finally is going to be our best option to make sure the driver
                    software quits after each run
                 */
                driver.quit();
            }
        }

    }

}
