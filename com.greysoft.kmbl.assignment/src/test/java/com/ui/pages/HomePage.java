package com.ui.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;

import com.constants.Browser;
import com.constants.Environment;
import com.utility.BrowserUtility;
import com.utility.PropertiesUtility;

public class HomePage extends BrowserUtility {

	private static final By SIGN_IN_LOCATOR_LINK = By.xpath("//a[normalize-space()='Signup / Login']");
	
	Logger logger = org.apache.logging.log4j.LogManager.getLogger(this.getClass());

	public HomePage(Browser browser) {
		super(browser);
		logger.info("Navigating to base URL");
		String url = PropertiesUtility.readProperty(Environment.QA, "BASE_URL");
		logger.info("Base URL: " + url);
		gotoURL(url);
		logger.info("Maximizing browser window");
		maximizeWindow();
		logger.info("Home Page loaded successfully");
	}

	public LoginPage goToLoginPage() {
		logger.info("Clicking on Sign In link to navigate to Login Page");
		clickOn(SIGN_IN_LOCATOR_LINK);
		logger.info("Navigated to Login Page");
		return new LoginPage(getDriver());
	}
}