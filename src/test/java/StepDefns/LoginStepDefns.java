package StepDefns;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import utils.Config;
import utils.DriverFactory;
import webPages.OpenCart_Webpage;

public class LoginStepDefns {

    private final Config config;
    private final OpenCart_Webpage openCartWebpage;

    public LoginStepDefns(Config config) {
        this.config = config;
        this.openCartWebpage =
                new OpenCart_Webpage(
                        DriverFactory.getDriver());
    }

    @Given("user is on login page")
    public void userIsOnLoginPage() {
        openCartWebpage.enterUsername(config.open_username);
    }

    @When("user enters username and password")
    public void userEntersUsernameAndPassword() {
        openCartWebpage.enterPassword(config.open_password);
    }

    @And("Click on login button")
    public void clickOnLoginButton() {
        openCartWebpage.clickLogin();
    }
}