package com.tests;

import java.util.Map;

import org.apache.logging.log4j.Logger;

import com.utility.LoggerUtility;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ApiClient {

	private final String baseURI;
	Logger logger = LoggerUtility.getLogger(this.getClass());

	public ApiClient(String baseURI) {
		logger.info("Initializing ApiClient");
		logger.info("Setting Base URI to: " + baseURI);
		logger.info("Base URI before setting: " + RestAssured.baseURI);
		this.baseURI = baseURI;
		logger.info("Base URI assigned to instance variable");
		logger.info("Base URI set successfully");
		logger.info("Base URI after setting: " + RestAssured.baseURI);
		RestAssured.baseURI = baseURI;
		logger.info("RestAssured Base URI before setting: " + RestAssured.baseURI);
		logger.info("RestAssured Base URI configured");
		logger.info("ApiClient initialized with Base URI: " + this.baseURI);
	}

	public Response get(String endpoint, Map<String, String> headers, Map<String, String> queryParams) {
		logger.info("Preparing GET request to endpoint: " + endpoint);
		return RestAssured.given().headers(headers).queryParams(queryParams).when().get(endpoint).then().extract()
				.response();
	}

	public Response post(String endpoint, Map<String, String> headers, Object body) {
		logger.info("Preparing POST request to endpoint: " + endpoint);
		return RestAssured.given().headers(headers).contentType(ContentType.JSON).body(body).when().post(endpoint)
				.then().extract().response();
	}

	public Response put(String endpoint, Map<String, String> headers, Object body) {
		logger.info("Preparing PUT request to endpoint: " + endpoint);
		return RestAssured.given().headers(headers).contentType(ContentType.JSON).body(body).when().put(endpoint).then()
				.extract().response();
	}
}
