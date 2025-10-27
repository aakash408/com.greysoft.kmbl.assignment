package com.ui.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.constants.Environment;
import com.ui.listeners.ExtentTestListener;
import com.utility.BrowserUtility;
import com.utility.LoggerUtility;
import com.utility.PropertiesUtility;
import java.time.Duration;

public class LoginPage extends BrowserUtility {

	public static final By SIGN_UP_SIGN_IN_BUTTON_LOGIN = By.xpath("//a[normalize-space()='Signup / Login']");
	public static final By EMAIL_TEXT_BOX_LOCATOR = By.xpath("//input[@data-qa='login-email']");
	public static final By PASSWORD_TEXT_BOX_LOCATOR = By.xpath("//input[@data-qa='login-password']");
	public static final By SUBMIT_LOGIN_BUTTON_LOCATOR = By.xpath("//button[normalize-space()='Login']");
	public static final By ERROR_MESSAGE_LOCATOR = By.xpath("//p[@style='color: red;']");
	public static final By LOGOUT_BUTTON_LOCATOR = By.xpath("//a[normalize-space()='Logout']");

	Logger logging = LoggerUtility.getLogger(this.getClass());
	ExtentTestListener extentListener = new ExtentTestListener();
	Logger logger = LoggerUtility.getLogger(this.getClass());

	public LoginPage(WebDriver driver) {
		super(driver);
		logging.info("Initializing LoginPage");
		String userName = PropertiesUtility.readProperty(Environment.QA, "USERNAME");
		logging.info("Username from properties: " + userName);
		String password = PropertiesUtility.readProperty(Environment.QA, "PASSWORD");
		logging.info("Password from properties: " + password);
		maximizeWindow();
		logging.info("LoginPage initialized successfully");
		// extentListener.captureScreenshot(existingDriver, "LoginPage_Initialized");
	}

	public MyAccountPage doLoginWith(String emailAddress, String passWord) {
		logging.info("Attempting login with email: " + emailAddress);
		WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(SIGN_UP_SIGN_IN_BUTTON_LOGIN));
		clickOn(SIGN_UP_SIGN_IN_BUTTON_LOGIN);
		enterText(EMAIL_TEXT_BOX_LOCATOR, emailAddress);
		enterText(PASSWORD_TEXT_BOX_LOCATOR, passWord);
		clickOn(SUBMIT_LOGIN_BUTTON_LOCATOR);
		return new MyAccountPage(getDriver());
	}

	public String getErrorMessage() {
		logging.info("Retrieving error message from login page");
		return getVisibleText(ERROR_MESSAGE_LOCATOR);
	}

	public void doLogout() {
		logging.info("Attempting to log out");
		clickOn(LOGOUT_BUTTON_LOCATOR);
		logging.info("Clicked on Logout button");
	}
}
