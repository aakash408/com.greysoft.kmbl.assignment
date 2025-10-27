package com.ui.pages;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.tests.ApiClient;
import com.utility.LoggerUtility;
import io.restassured.response.Response;

public class ApiTests {

	private ApiClient apiClient;
	Logger logger = LoggerUtility.getLogger(this.getClass());

	@BeforeClass
	public void setup() {
		logger.info("Setting up ApiClient for tests");
		String baseURI = "https://jsonplaceholder.typicode.com"; // example API
		logger.info("Base URI set to: " + baseURI);
		apiClient = new ApiClient(baseURI);
		logger.info("ApiClient initialized");
	}

	@Test
	public void testGetPost() {
		logger.info("Executing testGetPost");
		Response response = apiClient.get("/posts/1", Collections.emptyMap(), Collections.emptyMap());
		logger.info("GET request executed, verifying response");
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("Response status code is 200");
		Assert.assertEquals(response.jsonPath().getInt("id"), 1);
		logger.info("Response body contains expected post ID");
	}

	@Test
	public void testCreatePost() {
		logger.info("Executing testCreatePost");
		Map<String, Object> postBody = new HashMap<>();
		logger.info("Preparing POST request body");
		postBody.put("title", "foo");
		logger.info("Title set to 'foo'");
		postBody.put("body", "bar");
		logger.info("Body set to 'bar'");
		postBody.put("userId", 1);
		logger.info("UserID set to 1");

		Response response = apiClient.post("/posts", Collections.emptyMap(), postBody);
		logger.info("POST request executed, verifying response");
		Assert.assertEquals(response.getStatusCode(), 201);
		logger.info("Response status code is 201");
		Assert.assertEquals(response.jsonPath().getString("title"), "foo");
		logger.info("Response body contains expected title");
	}

	@Test
	public void testUpdatePost() {
		logger.info("Executing testUpdatePost");
		Map<String, Object> updateBody = new HashMap<>();
		logger.info("Preparing PUT request body");
		updateBody.put("id", 1);
		logger.info("ID set to 1");
		updateBody.put("title", "updated title");
		logger.info("Title set to 'updated title'");
		updateBody.put("body", "updated body");
		logger.info("Body set to 'updated body'");
		updateBody.put("userId", 1);
		logger.info("UserID set to 1");
		Response response = apiClient.put("/posts/1", Collections.emptyMap(), updateBody);
		logger.info("PUT request executed, verifying response");
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("Response status code is 200");
		Assert.assertEquals(response.jsonPath().getString("title"), "updated title");
		logger.info("Response body contains expected updated title");
	}
}
