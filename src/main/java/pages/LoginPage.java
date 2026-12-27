package pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameLocator = By.cssSelector("input[placeholder='Username']");
    private final By passwordLocator = By.cssSelector("input[placeholder='Password']");
    private final By loginButtonLocator = By.cssSelector("button[type='submit']");
    private final By errorMessageLocator = By.cssSelector(".oxd-alert-content.oxd-alert-content--error");
    private final By errorRequiredLocator1 = By.xpath("(//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message'][normalize-space()='Required'])[1]");
    private final By errorRequiredLocator2 = By.xpath("//div[@class='orangehrm-login-slot-wrapper']//div[1]//div[1]//span[1]");
    private final By loginForm = By.cssSelector(".orangehrm-login-wrapper");
    private final By formLoader = By.cssSelector(".oxd-form-loader");

    public LoginPage(WebDriver driver, Logger log) {
        super(driver, log);
    }

    public void openPage() {
        log.info("Opening login page");
        openUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        log.info("Waiting for login form to be displayed");
        waitForIsDisplayed(loginForm);
        log.info("Login page opened successfully");
    }

    public boolean isLoginPageDisplayed() {
        log.info("Verifying login form is displayed");
        return isDisplayed(loginForm);
    }

    public DashboardPage login(String user, String pwd) {
        log.info("Attempting to login with username: " + user);
        if (user == null || user.isEmpty()) {
            log.warn("Username is empty or null");
        }
        type(user, usernameLocator);
        type(pwd, passwordLocator);
        click(loginButtonLocator);
        log.info("Login credentials submitted");
        return new DashboardPage(driver, log);
    }

    public void negativeLogin(String user, String pwd) {
        log.info("Performing negative login with username: " + user);
        type(user, usernameLocator);
        type(pwd, passwordLocator);
        click(loginButtonLocator);
        waitForInvisibilityOfElement(formLoader);
        log.info("Negative login attempt submitted");
    }

    public boolean isErrorMessageDisplayed() {
        log.info("Checking if error message is displayed");
        try {
            waitForVisibilityOfWithCustomTimeout(errorMessageLocator, 5L);
            return true;
        } catch (Exception e) {
            log.debug("Error message locator not found with timeout");
        }
        
        boolean isError = isDisplayed(errorMessageLocator) || 
                         isDisplayed(errorRequiredLocator1) || 
                         isDisplayed(errorRequiredLocator2);
        log.info("Error message displayed: " + isError);
        return isError;
    }

    public String getErrorMessage() {
        log.info("Retrieving error message");
        try {
            String error = find(errorMessageLocator).getText();
            if (error != null && !error.isEmpty() && error.contains("Invalid credentials")) {
                log.info("Invalid credentials error found: " + error);
                return error;
            }
        } catch (Exception e) {
            log.debug("Error retrieving message from errorMessageLocator");
        }

        try {
            String requiredError = find(errorRequiredLocator1).getText();
            if (requiredError != null && !requiredError.isEmpty() && requiredError.toLowerCase().contains("required")) {
                log.info("Required field error found: " + requiredError);
                return requiredError;
            }
        } catch (Exception e) {
            log.debug("Error retrieving message from errorRequiredLocator1");
        }

        try {
            String requiredError2 = find(errorRequiredLocator2).getText();
            if (requiredError2 != null && !requiredError2.isEmpty() && requiredError2.toLowerCase().contains("required")) {
                log.info("Required field error found: " + requiredError2);
                return requiredError2;
            }
        } catch (Exception e) {
            log.debug("Error retrieving message from errorRequiredLocator2");
        }

        log.warn("No error message found, returning default message");
        return "No error message found";
    }

    

    public boolean isLoginButtonEnabled() {
        log.info("Checking if login button is enabled");
        return find(loginButtonLocator).isEnabled();
    }
}

