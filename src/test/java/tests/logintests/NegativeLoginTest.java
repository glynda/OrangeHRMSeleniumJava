package tests.logintests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DataProviderStorage;

public class NegativeLoginTest extends BaseTest {

    @Test(dataProvider = "negativeLoginData", dataProviderClass = DataProviderStorage.class)
    public void testNegativeLoginScenarios(String username, String password, String expectedError) {
        log.info("========== Test: Negative Login Scenario ==========");
        log.info("Username: " + username + ", Password: " + password);
        
        LoginPage loginPage = new LoginPage(driver, log);
        loginPage.openPage();
        
        loginPage.negativeLogin(username, password);
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for invalid/empty credentials");
        String actualErrorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(actualErrorMessage.toLowerCase().trim().contains(expectedError.toLowerCase()), 
            "Error message should match the expected error. Expected: " + expectedError + ", Actual: " + actualErrorMessage);
      
    }

    @Test
    public void testEmptyUsernameField() {
        log.info("========== Test: Empty Username Field ==========");
        
        LoginPage loginPage = new LoginPage(driver, log);
        loginPage.openPage();
        
        loginPage.negativeLogin("", "admin123");
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error should be displayed for empty username");
         String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.trim().equalsIgnoreCase("required"), 
            "Error message should indicate that the username is required");
      
    }

    @Test
    public void testEmptyPasswordField() {
        log.info("========== Test: Empty Password Field ==========");
        
        LoginPage loginPage = new LoginPage(driver, log);
        loginPage.openPage();
        
        loginPage.negativeLogin("Admin", "");
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error should be displayed for empty password");
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.trim().equalsIgnoreCase("required"), 
            "Error message should indicate that the password is required");
       
    }

    @Test
    public void testInvalidCredentials() {
        log.info("========== Test: Invalid Credentials ==========");
        
        LoginPage loginPage = new LoginPage(driver, log);
        loginPage.openPage();
        
        loginPage.negativeLogin("InvalidUser", "InvalidPassword");
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error should be displayed for invalid credentials");
        
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.toLowerCase().contains("invalid credentials"), 
            "Error message should indicate that the credentials are invalid");
       
      
    }

}

