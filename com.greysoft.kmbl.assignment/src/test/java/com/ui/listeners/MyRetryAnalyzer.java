package com.ui.listeners;

//import org.testng.IRetryAnalyzer;

public class MyRetryAnalyzer  { //implements IRetryAnalyzer

	/*private final static int MAX_NUMBER_OF_ATTAEMPS = Integer
			.parseInt(PropertiesUtility.readIntProperty(Environment.QA, "MAX_RETRY_ATTEMPTS"));
	private static int current_attempt = 1;
	Logger logger = org.apache.logging.log4j.LogManager.getLogger(this.getClass());

	@Override
	public boolean retry(ITestResult result) {
		logger.info("Retrying test: " + result.getMethod().getMethodName() + " - Attempt " + current_attempt + " of "
				+ MAX_NUMBER_OF_ATTAEMPS);
		if (current_attempt < MAX_NUMBER_OF_ATTAEMPS) {
			current_attempt++;
			logger.info("Retrying test: " + result.getMethod().getMethodName() + " - Next Attempt " + current_attempt
					+ " of " + MAX_NUMBER_OF_ATTAEMPS);
			return true;
		}
		return false;
		logger.info("Max retry attempts reached for test: " + result.getMethod().getMethodName());
	}*/

}
