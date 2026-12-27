package tests.logintests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.DataProviderStorage;

public class PositiveLoginTest extends BaseTest {

    @Test(dataProvider = "externalLoginData", dataProviderClass = DataProviderStorage.class)
    public void testSuccessfulLogin(String username, String password) {
        log.info("========== Test: Successful Login ==========");
        
        LoginPage loginPage = new LoginPage(driver, log);
        loginPage.openPage();
        
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), 
            "Login page should be displayed");
        log.info("Login page displayed successfully");
        
        DashboardPage dashboardPage = loginPage.login(username, password);
        
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), 
            "Dashboard should be displayed after successful login");
       
    }

   
}
