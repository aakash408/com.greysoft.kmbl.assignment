package com.ui.pages;

import java.time.Duration;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.utility.BrowserUtility;

public class MyAccountPage extends BrowserUtility {
	private static final By LOGOUT_BUTTON_LOCATOR = By.xpath("//a[normalize-space()='Logout']");
	private static final By USER_PROFILE_LOCATOR = By.xpath("//a[contains(text(),'Logged in as')]");
	//private static final By USER_NAME_LOCATOR = By.xpath("//b[normalize-space()='AAKASH GODAWARI GUPTA']");
	private static final By ERROR_MSG_LOCATOR = By.xpath("//p[contains(text(),\"error\")]/../ol/li");

	Logger logging = org.apache.logging.log4j.LogManager.getLogger(this.getClass());

	public MyAccountPage(WebDriver driver) {
		super(driver);
	}

	public boolean isUserLoggedIn() {
		try {
			logging.info("Checking if user is logged in by verifying visibility of user profile element");
			WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));
			logging.info("Waiting for user profile element to be visible");
			wait.until(ExpectedConditions.visibilityOfElementLocated(USER_PROFILE_LOCATOR));
			logging.info("User profile element is visible, user is logged in");
			return ( driver.get().findElement(USER_PROFILE_LOCATOR).isDisplayed());

		} catch (Exception e) {
			return false;
		}
	}

	public String getErrorMessage() {
		return getVisibleText(ERROR_MSG_LOCATOR);
	}

	public void doLogout() {
		logging.info("Logging out the user by clicking on Logout button");
		clickOn(LOGOUT_BUTTON_LOCATOR);
		logging.info("User logged out successfully");
	}

}
