package pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PersonalDetailsPage extends BasePage {
	

	private final By firstname = By.name("firstName");
	private final By middlename = By.name("middleName");
	private final By lastname = By.name("lastName");
	private final By saveButton = By.cssSelector("button[type='submit']");
	private final By successMessage = By.cssSelector(".oxd-text--toast-message");
	private final By formLoader = By.cssSelector(".oxd-form-loader");

    public PersonalDetailsPage(WebDriver driver, Logger log) {
        super(driver, log);
    }

    public boolean isPersonalDetailsDisplayed() {
		log.info("Verifying Personal Details page is displayed");
		waitForVisibilityOf(firstname);
		return isDisplayed(firstname);
	}

	public PersonalDetailsPage enterFirstName(String firstName) {
		log.info("Entering first name: " + firstName);
		waitForInvisibilityOfElement(formLoader);
		wait.until(ExpectedConditions.elementToBeClickable(firstname));
		WebElement firstNameElement = find(firstname);
		firstNameElement.click();
		firstNameElement.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		firstNameElement.sendKeys(Keys.DELETE);
		find(firstname).sendKeys(firstName);
		return this;
	}

	public PersonalDetailsPage enterMiddleName(String middleName) {
		log.info("Entering middle name: " + middleName);
		waitForInvisibilityOfElement(formLoader);
		wait.until(ExpectedConditions.elementToBeClickable(middlename));
		WebElement middleNameElement = find(middlename);
		middleNameElement.click();
		middleNameElement.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		middleNameElement.sendKeys(Keys.DELETE);
		find(middlename).sendKeys(middleName);
		return this;
	}

	public PersonalDetailsPage enterLastName(String lastName) {
		log.info("Entering last name: " + lastName);
		waitForInvisibilityOfElement(formLoader);
		wait.until(ExpectedConditions.elementToBeClickable(lastname));
		WebElement lastNameElement = find(lastname);
		lastNameElement.click();
		lastNameElement.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		lastNameElement.sendKeys(Keys.DELETE);
		find(lastname).sendKeys(lastName);
		return this;
	}

	public void enterPersonalDetails(String firstName, String middleName, String lastName) {
		log.info("Entering Personal Details with provided data");
		log.info("First Name: " + firstName);
		log.info("Middle Name: " + middleName);
		log.info("Last Name: " + lastName);
		
		enterFirstName(firstName);
		enterMiddleName(middleName);
		enterLastName(lastName);
	}

	public PersonalDetailsPage saveDetails() {
		log.info("Saving personal details");
		click(saveButton);
		return this;
	}

	public String getSuccessMessage() {
		log.info("Getting success message");
		String message = find(successMessage).getText();
		log.info("Success message: " + message);
		return message;
	}

	public String getFirstNameValue() {
		log.info("Getting first name value");
		String value = find(firstname).getAttribute("value");
		log.info("First name value: " + value);
		return value;
	}

	public String getMiddleNameValue() {
		log.info("Getting middle name value");
		String value = find(middlename).getAttribute("value");
		log.info("Middle name value: " + value);
		return value;
	}

	public String getLastNameValue() {
		log.info("Getting last name value");
		String value = find(lastname).getAttribute("value");
		log.info("Last name value: " + value);
		return value;
	}

	public void clearAllPersonalDetailsFields() {
		log.info("Clearing all personal details fields");
		find(firstname).clear();
		find(middlename).clear();
		find(lastname).clear();
		log.info("All fields cleared");
	}
}

