package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import pages.PersonalDetailsPage;
import utils.DataProviderStorage;

public class PersonalDetailsPageTest extends BaseTest {

    @Test(dataProvider = "externalLoginData", dataProviderClass = DataProviderStorage.class)
    public void testPersonalDetailsPageDisplay(String username, String password) {
        log.info("========== Test: Personal Details Page Display ==========");
        
        LoginPage loginPage = new LoginPage(driver, log);
        loginPage.openPage();
        DashboardPage dashboardPage = loginPage.login(username, password);
        
        PersonalDetailsPage personalDetailsPage = dashboardPage.myInfoLink();
        
        Assert.assertTrue(personalDetailsPage.isPersonalDetailsDisplayed(), 
            "Personal Details link should be displayed");
        
        log.info("Personal Details page display test PASSED");
    }

    @Test(dataProvider = "personalDetailsData", dataProviderClass = DataProviderStorage.class)
    public void testEnterPersonalDetailsWithRandomData(String firstName, String middleName, String lastName) {
        log.info("========== Test: Enter Personal Details With DataProvider ==========");
        
        LoginPage loginPage = new LoginPage(driver, log);
        loginPage.openPage();
        DashboardPage dashboardPage = loginPage.login("Admin", "admin123");
        PersonalDetailsPage personalDetailsPage = dashboardPage.myInfoLink();
        
        personalDetailsPage.enterPersonalDetails(firstName, middleName, lastName);
        
        String retrievedFirstName = personalDetailsPage.getFirstNameValue();
        String retrievedLastName = personalDetailsPage.getLastNameValue();
        String retrievedMiddleName = personalDetailsPage.getMiddleNameValue();
        
        Assert.assertEquals(retrievedFirstName, firstName, 
            "First name should match the entered value");
        Assert.assertEquals(retrievedMiddleName, middleName, 
            "Middle name should match the entered value");
        Assert.assertEquals(retrievedLastName, lastName, 
            "Last name should match the entered value");
        
        log.info("DataProvider data entry test PASSED");
    }

    @Test
    public void testCompleteWorkflow() {
        log.info("========== Test: Complete Workflow ==========");
        
        log.info("Step 1: Opening login page");
        LoginPage loginPage = new LoginPage(driver, log);
        loginPage.openPage();
        log.info("Login page displayed");
        
        log.info("Step 2: Login with valid credentials");
        DashboardPage dashboardPage = loginPage.login("Admin", "admin123");
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), 
            "Dashboard should be displayed after login");
        
        log.info("Step 3: Navigate to Personal Details");
        PersonalDetailsPage personalDetailsPage = dashboardPage.myInfoLink();
        Assert.assertTrue(personalDetailsPage.isPersonalDetailsDisplayed(), 
            "Personal Details page should be displayed");
        
        log.info("Step 4: Enter personal details");
        personalDetailsPage.enterPersonalDetails("Robert", "James", "Johnson");
        
        Assert.assertEquals(personalDetailsPage.getFirstNameValue(), "Robert");
        Assert.assertEquals(personalDetailsPage.getMiddleNameValue(), "James");
        Assert.assertEquals(personalDetailsPage.getLastNameValue(), "Johnson");
        
        log.info("Complete workflow test PASSED");
    }
}

