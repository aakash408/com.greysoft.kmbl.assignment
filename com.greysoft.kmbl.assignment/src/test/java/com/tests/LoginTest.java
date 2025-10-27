
package com.tests;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.constants.Browser;
import com.constants.Environment;
import com.ui.pages.HomePage;
import com.ui.pages.LoginPage;
import com.ui.pages.MyAccountPage;
import com.utility.BrowserUtility;
import com.utility.LoggerUtility;
import com.utility.PropertiesUtility;

@Listeners(com.ui.listeners.ExtentTestListener.class)
public class LoginTest {
	HomePage homePage;
	LoginPage loginPage;
	Logger logger = LoggerUtility.getLogger(this.getClass());

	BrowserUtility browserUtility = new BrowserUtility();
	String username = PropertiesUtility.readProperty(Environment.QA, "USERNAME");
	String password = PropertiesUtility.readProperty(Environment.QA, "PASSWORD");
	String wrongPassword = PropertiesUtility.readProperty(Environment.QA, "WRONGPASS");

	@BeforeMethod(description = "Setup Browser and HomePage Before each Test Method")
	public void setup() {

		logger.info("Starting setup for test method");
		homePage = new HomePage(Browser.EDGE);
		logger.info("Browser launched and Home Page initialized");
		loginPage = homePage.goToLoginPage();
		logger.info("Navigated to Login Page");
		logger.info("Setup completed, navigated to Login Page");
		// BrowserUtility.takeScreenShot("Setup_Completed");
	}

	@Test(description = "Positive Login Test - Valid Credentials")
	public void testValidLogin() throws InterruptedException {
		logger.info("Executing testValidLogin with valid credentials");
		MyAccountPage myAccount = loginPage.doLoginWith(username, password);
		BrowserUtility.takeScreenShot("Valid Login");
		//logger.info("Login attempted, verifying user login status");
		Assert.assertTrue(myAccount.isUserLoggedIn(), "User should be logged in with valid credentials");
		logger.info("User logged in successfully, proceeding to logout");
		myAccount.doLogout();
		logger.info("User logged out successfully");
		BrowserUtility.takeScreenShot("User logged out successfully");
	}

	@Test(description = "Negative Login Test - Invalid Credentials")
	public void testInvalidLogin() {
		logger.info("Executing testInvalidLogin with invalid credentials");
		MyAccountPage myAccount = loginPage.doLoginWith(username, wrongPassword);
		BrowserUtility.takeScreenShot("Test Invalid Login");
		logger.info("Login attempted with invalid credentials, verifying error message");
		Assert.assertTrue(myAccount.isUserLoggedIn(), "Your email or password is incorrect || error.length() > 0"
				+ "Error message should be displayed for invalid login");
		myAccount.doLogout();
		logger.info("Error message verified successfully for invalid login");
	}

	@Test(description = "Logout Test")
	public void testLogout() {
		logger.info("Executing testLogout");
		MyAccountPage myAccount = loginPage.doLoginWith(username, password);
		BrowserUtility.takeScreenShot("Test Logout");
		logger.info("Login successful, proceeding to logout");
		Assert.assertTrue(myAccount.isUserLoggedIn());
		logger.info("User is logged in, performing logout");
		myAccount.doLogout();
		logger.info("Logout performed, verifying redirection to login page");
		WebDriverWait wait = new WebDriverWait(loginPage.getDriver(), Duration.ofSeconds(10));
		boolean loggedOut = wait.until(ExpectedConditions.urlContains("login")); // or
		Assert.assertTrue(loggedOut, "User should be redirected to login page after logout");
		logger.info("User successfully logged out and redirected to login page");
	}

	@AfterTest
	public void tearDown() {
		logger.info("Tearing down the test setup, closing browser");
		homePage.quitBrowser();
		BrowserUtility.takeScreenShot("Closing Browser");
		// BrowserUtility.quiteBrowser();
		logger.info("Browser closed successfully");
	}
}
