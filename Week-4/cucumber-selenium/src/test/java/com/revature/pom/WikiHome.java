package com.revature.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class WikiHome {

    private WebDriver driver;

    private String URL = "https://www.wikipedia.org/";

    @FindBy(id = "js-link-box-en")
    private WebElement englishLink;

    @FindBy(id = "js-link-box-es")
    private WebElement spanishLink;

    /*
        findElement will throw an ElementNotFoundException if an element can not be found with the given locator strategy.
        findElements simply returns an empty list if no element is found. Use findElements if you are not sure if an
        element is present or not
     */
    @FindBy(className = "frb-header-minimize-icon")
    private List<WebElement> giveMeMoneyBanner;

    public WikiHome(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    private void checkAndRemoveBanner(){
        if(!giveMeMoneyBanner.isEmpty() && giveMeMoneyBanner.getFirst().isDisplayed()){
            giveMeMoneyBanner.getFirst().click();
        }
    }

    public void goToWikiHome(){
        driver.get(URL);
    }

    public void clickLanguageLink(String language){
        checkAndRemoveBanner();
        if(language.equals("English")){
            englishLink.click();
        } else if (language.equals("Spanish")){
            spanishLink.click();
        } else {
            throw new RuntimeException("Unsupported language selected");
        }
    }



}
