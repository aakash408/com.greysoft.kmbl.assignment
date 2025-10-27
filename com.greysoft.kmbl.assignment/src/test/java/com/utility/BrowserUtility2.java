package com.utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserUtility2 {

	// protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	protected static WebDriver driver;
	public BrowserUtility2(com.constants.Browser browser) {
		launchBrowser(browser);
	}

	public WebDriver getDriver() {
		return driver;
	}

	// Overloaded constructor for existing driver reuse (used in page chaining)
	public BrowserUtility2(WebDriver driver) {
		this.driver = driver;
	}

	public BrowserUtility2() {
		// TODO Auto-generated constructor stub
	}

	public void launchBrowser(com.constants.Browser browser) {
		System.out.println("BrowserUtility: requested browser -> " + browser);
		try {
			if (browser == com.constants.Browser.CHROME) {
				driver = new ChromeDriver();
			} else if (browser == com.constants.Browser.FIREFOX) {
				driver = new FirefoxDriver();
			} else if (browser == com.constants.Browser.EDGE) {
				driver = new EdgeDriver();
			} else if (browser == com.constants.Browser.SAFARI) {
				driver = new SafariDriver();
			} else {
				throw new IllegalArgumentException(
						"Unsupported browser! Valid options: CHROME, FIREFOX, EDGE, SAFARI.");
			}
			System.out.println("BrowserUtility: WebDriver initialized -> "
					+ (driver != null ? driver.getClass().getName() : "null"));
		} catch (Throwable t) {
			System.err.println("BrowserUtility: failed to initialize WebDriver for browser " + browser + ". Cause: "
					+ t.getMessage());
			t.printStackTrace();
			throw t;
		}
	}

	public void gotoURL(String url) {
		System.out.println("BrowserUtility: navigating to URL -> " + url);
		if (url == null || url.trim().isEmpty()) {
			System.err.println(
					"BrowserUtility: Provided URL is null or empty. Aborting navigation to avoid blank browser.");
			throw new IllegalArgumentException(
					"URL is null or empty. Check your properties file or the Environment passed to PropertiesUtility.");
		}
		driver.get(url);
	}

	public void maximizeWindow() {
		driver.manage().window().maximize();
	}

	public void clearCookie() {
		driver.manage().deleteAllCookies();
	}

	public void clickOn(By locator) {
		WebElement element = driver.findElement(locator);
		element.click();
	}

	public void enterText(By locator, String textToEnter) {
		WebElement element = driver.findElement(locator);
		element.sendKeys(textToEnter);
	}

	public String getVisibleText(By locator) {
		WebElement element = driver.findElement(locator);
		return element.getText();
	}

	public void quitBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}

	public static void quiteBrowser() {
		// TODO Auto-generated method stub

	}

	public static String takeScreenShot(String name) {
		TakesScreenshot screenShot = (TakesScreenshot) driver;
		File screenShortData = screenShot.getScreenshotAs(OutputType.FILE);
		Date date = new Date();
		SimpleDateFormat formate = new SimpleDateFormat("HH-mm-ss");
		String timeStamp = formate.format(date);
		String filePath = System.getProperty("user.dir") + "//screenshots//" + name + " - " + timeStamp + ".png";
		File screenShortFile = new File(filePath);
		try {
			FileUtils.copyFile(screenShortData, screenShortFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return filePath;
	}

	public static void TakeSCreenShot(String string) {
		// TODO Auto-generated method stub

	}
}
