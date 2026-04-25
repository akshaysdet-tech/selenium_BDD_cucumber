package webPages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OpenCart_Webpage {


    // Locators
    @FindBy(xpath = "//input[@placeholder='Username']")
    @CacheLookup
    private WebElement usernameField;

    @FindBy(xpath = "//input[@name='password']")
    @CacheLookup
    private WebElement passwordField;

    @FindBy(xpath = "(//input[@type='submit'])[1]")
    private WebElement loginButton;


    WebDriver driver;

        // Constructor
        public OpenCart_Webpage(WebDriver driver) {
            this.driver = driver;
            PageFactory.initElements(driver, this);

        }

        public OpenCart_Webpage enterUsername(String username) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(ExpectedConditions.visibilityOf(usernameField)).sendKeys(username);
            //usernameField.sendKeys(username);
            return this;
        }

        public OpenCart_Webpage enterPassword(String password) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
           wait.until(ExpectedConditions.visibilityOf(passwordField)).sendKeys(password);
           return this;
        }

        public OpenCart_Webpage clickLogin() {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            loginButton.click();
            return this;
        }

}

