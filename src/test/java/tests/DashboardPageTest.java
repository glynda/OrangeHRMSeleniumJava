package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.DataProviderStorage;

public class DashboardPageTest extends BaseTest {

    @Test(dataProvider = "externalLoginData", dataProviderClass = DataProviderStorage.class)
    public void testDashboardIsDisplayedAfterLogin(String username, String password) {
        log.info("========== Test: Dashboard Display After Login ==========");
        
        LoginPage loginPage = new LoginPage(driver, log);
        loginPage.openPage();
        DashboardPage dashboardPage = loginPage.login(username, password);
        
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), 
            "Dashboard should be displayed after successful login");
                
    }


    @Test(dataProvider = "externalLoginData", dataProviderClass = DataProviderStorage.class)
    public void testNavigationToMyInfo(String username, String password) {
        log.info("========== Test: Navigation to My Info ==========");
        
        LoginPage loginPage = new LoginPage(driver, log);
        DashboardPage dashboardPage = loginPage.login(username, password);
        
        Assert.assertTrue(dashboardPage.isMyInfoLinkPresent(), 
            "My Info link should be present");
        
        pages.PersonalDetailsPage personalDetailsPage = dashboardPage.myInfoLink();
                
        Assert.assertTrue(personalDetailsPage.isPersonalDetailsDisplayed(), 
            "Personal Details page should be displayed");
        
        
    }

}

