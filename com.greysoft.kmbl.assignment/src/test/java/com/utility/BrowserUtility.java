package com.utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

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

public class BrowserUtility {

	// ThreadLocal WebDriver for thread-safe driver instance per thread
	protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private String UNIQUE_FOLDER = "";
	private static String uniqueId = "";
	//

	public BrowserUtility(com.constants.Browser browser) {
		launchBrowser(browser);

	}

	public BrowserUtility() {
		// Empty constructor for reuse patterns
	}

	public BrowserUtility(WebDriver driver) {
		setDriver(driver);
	}

	public void setDriver(WebDriver driverInstance) {
		driver.set(driverInstance);
	}

	public WebDriver getDriver() {
		return driver.get();
	}

	public void launchBrowser(com.constants.Browser browser) {
		WebDriver webDriver;
		try {
			switch (browser) {
			case CHROME:
				webDriver = new ChromeDriver();
				break;
			case FIREFOX:
				webDriver = new FirefoxDriver();
				break;
			case EDGE:
				webDriver = new EdgeDriver();
				break;
			case SAFARI:
				webDriver = new SafariDriver();
				break;
			default:
				throw new IllegalArgumentException("Unsupported browser: " + browser);
			}
			driver.set(webDriver);
			System.out.println("WebDriver initialized -> " + webDriver.getClass().getName());
		} catch (Throwable t) {
			System.err.println("Failed to initialize WebDriver for " + browser + ": " + t.getMessage());
			t.printStackTrace();
			throw t;
		}
	}

	public void gotoURL(String url) {
		if (url == null || url.trim().isEmpty()) {
			throw new IllegalArgumentException("URL is null or empty");
		}
		getDriver().get(url);
	}

	public void maximizeWindow() {
		getDriver().manage().window().maximize();
	}

	public void clearCookies() {
		getDriver().manage().deleteAllCookies();
	}

	public void clickOn(By locator) {
		WebElement element = getDriver().findElement(locator);
		element.click();
	}

	public void enterText(By locator, String text) {
		WebElement element = getDriver().findElement(locator);
		element.sendKeys(text);
	}

	public String getVisibleText(By locator) {
		WebElement element = getDriver().findElement(locator);
		return element.getText();
	}

	public void quitBrowser() {
		if (getDriver() != null) {
			getDriver().quit();
			driver.remove(); // remove to prevent memory leaks
		}
	}

	public static String takeScreenShot(String name) {
		WebDriver currentDriver = driver.get();
		if (currentDriver == null) {
			System.err.println("Cannot take screenshot. Driver is null");
			return null;
		}

		String dateFolder = new SimpleDateFormat("yyyy-MM-dd").format(new Date());

		// Take screenshot
		TakesScreenshot screenShot = (TakesScreenshot) currentDriver;
		File srcFile = screenShot.getScreenshotAs(OutputType.FILE);

		// Initialize uniqueId only once
		if (uniqueId == null || uniqueId.isEmpty()) {
			uniqueId = createUniqueID();
		}

		// Base folder path with date and unique run folder
		String basePath = System.getProperty("user.dir") + File.separator + "screenshots" + File.separator + dateFolder
				+ File.separator + "Run_" + uniqueId;

		// Create folder if it doesn't exist
		File folder = new File(basePath);
		if (!folder.exists()) {
			folder.mkdirs();
		}

		// File name with timestamp
		String timeStamp = new SimpleDateFormat("HH-mm-ss-SSS").format(new Date());
		String fileName = name + " - " + timeStamp + ".png";

		// Full file path inside the created folder
		String filePath = basePath + File.separator + fileName;

		File destFile = new File(filePath);
		try {
			FileUtils.copyFile(srcFile, destFile);
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}

		System.out.println("Screenshot saved to: " + destFile.getAbsolutePath());
		return filePath;
	}

	/*
	 * public static String takeScreenShot(String name) { WebDriver currentDriver =
	 * driver.get(); if (currentDriver == null) {
	 * System.err.println("Cannot take screenshot. Driver is null"); return null; }
	 * String dateFolder = new SimpleDateFormat("yyyy-MM-dd").format(new Date()); //
	 * Take screenshot TakesScreenshot screenShot = (TakesScreenshot) currentDriver;
	 * File srcFile = screenShot.getScreenshotAs(OutputType.FILE);
	 * 
	 * // Create folder with current date and time if(uniqueId=="") uniqueId
	 * =createUniqueID(); // Or use: new
	 * SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date())
	 * 
	 * String basePath = System.getProperty("user.dir") + File.separator +
	 * "screenshots" + File.separator + dateFolder + File.separator ;
	 * 
	 * String folderPath = basePath + File.separator + "Run_" + uniqueId;
	 * 
	 * File folder = new File(folderPath); if (!folder.exists()) { folder.mkdirs();
	 * }
	 * 
	 * // File name with precise timestamp (milliseconds) String timeStamp = new
	 * SimpleDateFormat("HH-mm-ss-SSS").format(new Date()); String filePath =
	 * basePath + File.separator + name + " - " + timeStamp + ".png";
	 * 
	 * // Save file File destFile = new File(folder+filePath); try {
	 * FileUtils.copyFile(srcFile, destFile); } catch (IOException e) {
	 * e.printStackTrace(); return null; }
	 * 
	 * System.out.println("Screenshot saved to: " + destFile.getAbsolutePath());
	 * return filePath; }
	 * 
	 * 
	 * /* public static String takeScreenShot(String name) { WebDriver currentDriver
	 * = driver.get(); if (currentDriver == null) {
	 * System.err.println("Cannot take screenshot. Driver is null"); return null; }
	 * TakesScreenshot screenShot = (TakesScreenshot) currentDriver; File srcFile =
	 * screenShot.getScreenshotAs(OutputType.FILE);
	 * 
	 * String timeStamp = new SimpleDateFormat("HH-mm-ss-SSS").format(new Date());
	 * 
	 * String filePath = System.getProperty("user.dir") + "/screenshots/" + name +
	 * " - " + timeStamp + ".png"; File destFile = new File(filePath); try {
	 * FileUtils.copyFile(srcFile, destFile); } catch (IOException e) {
	 * e.printStackTrace(); return null; } return filePath; }
	 */

	private static String createUniqueID() {
		// TODO Auto-generated method stub
		return UUID.randomUUID().toString();
	}

	public static void quiteBrowser() {
		// TODO Auto-generated method stub

	}
}
