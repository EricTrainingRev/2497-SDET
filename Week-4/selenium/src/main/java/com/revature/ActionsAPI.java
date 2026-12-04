package com.revature;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ActionsAPI {

    /*
        The ActionsAPI is Selenium's way of giving us fine-tune control over the keyboard, mouse (and pen and touch),
        and scroll wheel. Most automation can be handled with the standard driver selector strategies and simple
        interactions with WebElements, but for anything complex or anything that requires you to take into consideration
        things like tracking the mouse, or tracking individual key strokes, that sort of thing, the ActionsAPI is a
        better tool for those needs.

        This example navigates the easy maze exercise
     */

    public static void main(String[] args) {
        WebDriver driver = null;
        try{
            driver = new ChromeDriver();
            driver.get("file://C:\\Users\\EricSuminski\\Desktop\\2497-SDET\\Week-4\\Activities\\Maze-Runner\\easy-maze.html");
            List<WebElement> buttons = driver.findElements(By.tagName("button"));
            WebElement startButton = buttons.getFirst();
            WebElement finishButton = buttons.getLast();
            List<WebElement> rows = driver.findElements(By.className("row"));
            Map<Integer, WebElement> firstRowTargets = fillRowTargetMap(rows.getFirst());
            Map<Integer, WebElement> secondRowTargets = fillRowTargetMap(rows.get(1));
            Map<Integer, WebElement> thirdRowTargets = fillRowTargetMap(rows.getLast());
            new Actions(driver)
                    .pause(Duration.ofSeconds(5))
                    .moveToElement(startButton)
                    .click()
                    .moveToElement(firstRowTargets.get(0))
                    .pause(Duration.ofSeconds(1))
                    .moveToElement(firstRowTargets.get(1))
                    .pause(Duration.ofSeconds(1))
                    .moveToElement(firstRowTargets.get(2))
                    .pause(Duration.ofSeconds(1))
                    .moveToElement(firstRowTargets.get(3))
                    .pause(Duration.ofSeconds(1))
                    .moveToElement(secondRowTargets.get(1))
                    .pause(Duration.ofSeconds(1))
                    .moveToElement(thirdRowTargets.get(3))
                    .pause(Duration.ofSeconds(1))
                    .moveToElement(thirdRowTargets.get(2))
                    .pause(Duration.ofSeconds(1))
                    .moveToElement(thirdRowTargets.get(1))
                    .pause(Duration.ofSeconds(1))
                    .moveToElement(thirdRowTargets.get(0))
                    .pause(Duration.ofSeconds(1))
                    .click(finishButton)
                    .perform();

            Alert alertMessage = driver.switchTo().alert();
            String message = alertMessage.getText();
            alertMessage.accept();
            System.out.println(message);
        } finally {
            if (driver != null){
                driver.quit();
            }
        }
    }

    public static Map<Integer, WebElement> fillRowTargetMap(WebElement row){
        Map<Integer, WebElement> targets = new HashMap<>();
        List<WebElement> divsInRow = row.findElements(By.tagName("div"));
        for(int x = 0; x < divsInRow.size(); x++){
            WebElement div = divsInRow.get(x);
            targets.put(x, div);
        }
        return targets;
    }

}
