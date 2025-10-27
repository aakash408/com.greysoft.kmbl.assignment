package com.tests;

import com.constants.Browser;
import com.utility.BrowserUtility;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class TestBase {
	protected WebDriver driver;
	protected BrowserUtility browserUtility;

	@BeforeClass
	public void setUp() {

		browserUtility = new BrowserUtility(Browser.EDGE);
		driver = browserUtility.getDriver();
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	public void getInstance() {
		// TODO Auto-generated method stub

	}

}
