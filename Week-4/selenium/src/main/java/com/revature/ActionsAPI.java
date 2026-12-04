package com.revature;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class ActionsAPI {

    /*
        The ActionsAPI is Selenium's way of giving us fine-tune control over the keyboard, mouse (and pen and touch),
        and scroll wheel. Most automation can be handled with the standard driver selector strategies and simple
        interactions with WebElements, but for anything complex or anything that requires you to take into consideration
        things like tracking the mouse, or tracking individual key strokes, that sort of thing, the ActionsAPI is a
        better tool for those needs.
     */

    public static void main(String[] args) {
        WebDriver driver = null;
        try{
            driver = new ChromeDriver();
            driver.get("https://www.wikipedia.org/");

            WebElement englishLink = driver.findElement(By.id("js-link-box-en"));

            Actions myActionsObject = new Actions(driver)
                    .moveToElement(englishLink)
                    .pause(Duration.ofSeconds(1))
                    .click();

            Action firstSet = myActionsObject.build();

            myActionsObject.moveToElement(driver.findElement(By.id("who cares")));

            Action secondSet = myActionsObject.build();


        } finally {
            if (driver != null){
                driver.quit();
            }
        }
    }

}
