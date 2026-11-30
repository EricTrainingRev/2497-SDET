package com.revature;

/*
    Whenever you need to perform multiple forms of automated actions on the same web page you should strongly consider
    creating a Page Object Model (POM). A POM is a class used to store references to commonly interacted with web elements
    and to hold methods to perform repeated actions on those elements. Think of it as a class that represents your web
    page. This can significantly reduce the amount of boilerplate code you need to write for your automation. Usually
    you would have 1 POM class per web page you interact with
 */

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

// this will be a POM for the Wikipedia home page
public class PageObjectModel {

    // All POMS should have a reference to the Driver you are using
    private WebDriver driver;

    private final String URL = "https://www.wikipedia.org/";

    // each element you know you will interact with can have a field in the POM
    @FindBy(id = "js-link-box-en")// this tells the PageFactory to use the id locator strategy with the given value
    private WebElement englishLink;

    @FindBy(id = "searchInput")
    private WebElement searchInput;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    public PageObjectModel(WebDriver driver){
        this.driver = driver;
        /*
            PageFactory is a helper class provided in the Selenium library to help simplify our POM code. We can use
            the PageFactory to tell Selenium to create/assign the WebElement value for the fields of our object EVERY
            TIME we reference those fields. The reason this is important is because, one, we don't have to do it
            ourselves, and two, it helps us to avoid "StaleElementReferenceException" issues.

            To actually tell Selenium how to create your WebElements you annotate your fields with the selector strategy
            and value to look for
         */
        PageFactory.initElements(driver, this);
    }

    public void openWikipediaHomePage(){
        driver.get(URL);
    }

    public void clickEnglishLink(){
        englishLink.click();
    }

    public void enterSearchValue(String input){
        searchInput.sendKeys(input);
    }

    public void searchForValue(){
        searchButton.click();
    }



}
