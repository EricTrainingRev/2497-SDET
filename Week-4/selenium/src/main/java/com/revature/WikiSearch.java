package com.revature;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.List;

public class WikiSearch {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = null;
        try{
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            driver = new ChromeDriver(options);
            driver.get("https://www.wikipedia.org/");
            WebElement searchBar = driver.findElement(By.id("searchInput"));
            /*
                If you ever want to input content into an element sendKeys is the simpliest option. This will simulate a
                user typing in the String value you provide. Something to be aware of is that the text content will be
                added as a single input event: if you need to validate the web page responds to each individual key stroke
                you will need to use the Actions API
             */
            searchBar.sendKeys("puppy");
            /*
                If you need to specify the element you want is inside of a known parent element, you can first target
                the parent and then call findElement on that parent to limit Selenium's search to child elements of
                that parent
             */
            WebElement searchForm = driver.findElement(By.id("search-form"));
            // this gives us the button inside the search form, the other buttons on the page are not child elements
            // of the form, and therefore not in scope of Selenium's search
            WebElement searchButton = searchForm.findElement(By.tagName("button"));
            /*
                another option if your css selector strategy is not working is to find all the elements that match your
                criteria and search through them to find the specific element you want
             */
            List<WebElement> buttons = driver.findElements(By.tagName("button"));
            for(WebElement button : buttons){
                if(button.getText() != null && button.getText().equals("Search")){
                    System.out.println("found the button I want! I can do something with it");
                }
            }
            /*
                This is here because at the time of this demo Wikipedia was doing their donation drive, so a pop-up was
                blocking the search button. This section of code checks for the pop-up and closes it if it is present
             */
            List<WebElement> possibleBlocker = driver.findElements(By.className("frb-header-minimize-icon"));
            if(possibleBlocker.size() >= 1){
                possibleBlocker.getFirst().click();
            }
            searchButton.click();
            System.out.println(driver.getTitle());
        } finally {
            if (driver != null){
                driver.quit();
            }
        }
    }
}
