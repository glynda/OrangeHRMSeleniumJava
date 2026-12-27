package pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DashboardPage extends BasePage {

	private By myInfo = By.linkText("My Info");
	private By dashboard = By.cssSelector(".oxd-topbar-header-breadcrumb");

    public DashboardPage(WebDriver driver, Logger log) {
        super(driver, log);
    }

    public boolean isDashboardDisplayed() {
		log.info("Verifying Dashboard is displayed");
		waitForVisibilityOf(dashboard);
		return isDisplayed(dashboard);
	}

    public PersonalDetailsPage myInfoLink() {
		log.info("Clicking on My Info link");
		wait.until(ExpectedConditions.elementToBeClickable(myInfo));
		click(myInfo);
		log.info("My Info link clicked, navigating to Personal Details page");
        return new PersonalDetailsPage(driver, log);
	}

	public boolean isMyInfoLinkPresent() {
		log.info("Checking if My Info link is present");
		return isDisplayed(myInfo);
	}	
	
}

