package com.revature;

import com.revature.pom.WikiHome;
import org.junit.platform.suite.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import static io.cucumber.core.options.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.revature.step")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:reports/cucumber-report.html, junit:reports/cucumber-report.xml")
@IncludeTags({"Epic2"})
public class TestRunner {
    public static WebDriver driver = null;
    public static WikiHome wikiHome;
    public static WebDriverWait wait;
    public static int screenshotCount;
    public static String currentScenario;
}
