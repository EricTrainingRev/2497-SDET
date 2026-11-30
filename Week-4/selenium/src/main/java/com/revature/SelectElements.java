package com.revature;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectElements {
    public static void main(String[] args) {
        WebDriver driver = null;
        try{
            driver = new ChromeDriver();
            driver.get("https://www.wikipedia.org/");
            WebElement element = driver.findElement(By.id("searchLanguage"));
            /*
                Select elements are unique in that they have their own class to facilitate choosing a value. You first
                find the web element and save it as a generic WebElement object, then you pass that object as the argument
                to a Select object constructor.
             */
            Select languageSelect = new Select(element);
            /*
                Once you have your Select object you have multiple options for how to choose a value for that element:
                - you can target an option by its index position in the options list
                - you can target an option by its value
                - you can target an option by its text (or sub-string in its text)
             */
            languageSelect.selectByValue("de");
        } finally {
            if (driver != null){
                driver.quit();
            }
        }
    }
}
