package com.ui.listeners;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.constants.Browser;
import com.utility.BrowserUtility;
import com.utility.LoggerUtility;

public class ExtentTestListener implements ITestListener {

	private static ExtentReports extent = com.utility.ExtentReportUtility.getInstance();
	private static ExtentTest test;
	Logger logger = LoggerUtility.getLogger(this.getClass());
	private WebDriver driver;
	Logger log = LoggerUtility.getLogger(ExtentTestListener.class);

	@Override
	public void onTestStart(ITestResult result) {
		logger.info("Starting test: " + result.getMethod().getMethodName());
		test = extent.createTest(result.getMethod().getMethodName());
		logger.info("Test started: " + result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		logger.info("Test passed: " + result.getMethod().getMethodName());
		test.log(Status.PASS, "Test passed");
		logger.info("Capturing screenshot for passed test: " + result.getMethod().getMethodName());
		captureScreenshot(driver, result, Status.PASS);
		logger.info("Screenshot captured for passed test: " + result.getMethod().getMethodName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		logger.error("Test failed: " + result.getMethod().getMethodName() + " - " + result.getThrowable());
		test.log(Status.FAIL, "Test failed: " + result.getThrowable());

		Object currentClass = result.getInstance();
		BrowserUtility browserUtilityInstance = new BrowserUtility(Browser.EDGE);

		logger.info("Capturing screenshot for failed test: " + result.getMethod().getMethodName());
		captureScreenshot(driver, result, Status.FAIL);
	}

	private void captureScreenshot(WebDriver driver2, ITestResult result, Status fail) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onFinish(ITestContext context) {
		logger.info("Finishing test context: " + context.getName());
		extent.flush();
		logger.info("Extent report flushed for test context: " + context.getName());
	}

	public String captureScreenshot(WebDriver driver, String activityName) {
		// Create timestamp
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String fileName = activityName + "_" + timestamp + ".png";
		String filePath = System.getProperty("user.dir") + "//screenshots//" + fileName;
		logger.info("*********************************************************");
		logger.info("Screenshot file path: " + filePath);
		logger.info("*********************************************************");
		// Take screenshot
		File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File destFile = new File(filePath);

		try {
			FileUtils.copyFile(srcFile, destFile);
			System.out.println("📸 Screenshot captured: " + filePath);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return filePath;
	}

}
