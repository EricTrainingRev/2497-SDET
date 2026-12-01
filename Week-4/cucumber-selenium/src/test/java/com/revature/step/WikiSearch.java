package com.revature.step;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import static com.revature.TestRunner.*;

public class WikiSearch {
    @When("user looks up puppy")
    public void user_looks_up_puppy() {
        wikiHome.searchForPuppy();
    }
    @Then("user should be sent to the puppy page")
    public void user_should_be_sent_to_the_puppy_page() {
        wikiHome.waitForPageToChange();
        Assertions.assertEquals("Puppy - Wikipedia", driver.getTitle());
    }
}
