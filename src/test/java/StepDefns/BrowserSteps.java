package StepDefns;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import utils.Config;
import utils.DriverFactory;

public class BrowserSteps {
       WebDriver driver= DriverFactory.getDriver();


        @Given("user opens OpenCart application")
        public void openApplication() {
            DriverFactory.getDriver().get("https://www.saucedemo.com/");
        }

        @When("user refreshes browser")
        public void refreshBrowser() {
            DriverFactory.getDriver().navigate().refresh();
        }

        @When("user navigates back")
        public void navigateBack() {
            DriverFactory.getDriver().navigate().back();
        }

        @Then("page title should contain {string}")
        public void verifyTitle(String expectedTitle) {
            String actual = DriverFactory.getDriver().getTitle();
            if(!actual.contains(expectedTitle)) {
                throw new RuntimeException("Title mismatch");
            }
        }
}


