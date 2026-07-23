package com.ds.stepdefs.suppliers;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.Assert;

import com.ds.Endpoints.GetProductDetailsBySupplierSkuEndpoint;
import com.ds.Endpoints.GetProductSpecificationsBySupplierItemnumberEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetProductSpecificationsBySupplierItemnumberSteps {

	private static Scenario scenario;
	private static RestResponse response;
	private static Status statusCode;

	private Set<String> actualValues = new HashSet<>();
	Set<String> expectedKeys = new HashSet<>();

	@Before
	public void beforeScenario(Scenario scenario) {
		GetProductSpecificationsBySupplierItemnumberSteps.scenario = scenario;
		expectedKeys.add("Accessory Type");
		expectedKeys.add("Size (text)");
		expectedKeys.add("Weight");

	}

	// Helper method to log response
	private void logResponse(String message) {
		scenario.log("Status Code: " + response.getStatusCode());
		scenario.log(message + " Response Body: " + response.getContent());
	}

	// 200 OK scenario
	@When("Get the product specifications by the item number and supplier")
	public void getProductSpecificationsByValidSupplierAndItemNumber() {
		response = GetProductSpecificationsBySupplierItemnumberEndpoint
				.getProductSpecificationsBySupplierAndItemNumber();
	}

	@Then("list of all product specifications by item number and supplier are received")
	public void verifySuccessfulProductSpecificationsResponse() {
		logResponse("Product specifications received.");
		actualValues = GetProductSpecificationsBySupplierItemnumberEndpoint
				.getProductSpecificationAttributeKeys(response);
		Assert.assertEquals("Expected ProductSpecifications not Found", expectedKeys, actualValues);
	}

	// 404 - valid supplier, invalid item number
	@When("Get the product specifications list with the valid supplier and invalid item number")
	public void getProductSpecificationsWithValidSupplierInvalidItem() {
		response = GetProductSpecificationsBySupplierItemnumberEndpoint
				.getProductSpecificationsByValidSupplierInvalidItemNumber();
	}

	@Then("item number for product specifications not found error received")
	public void verifyNotFoundForInvalidItemNumber() {
		logResponse("404 - Invalid item number.");
		Assert.assertEquals("Expected 404 is not recieved", 404, response.getStatusCode());
	}

	// 400 - missing mandatory data
	@When("Get the product specifications list with missing mandatory data")
	public void getProductSpecificationsWithMissingMandatoryData() {
		response = GetProductSpecificationsBySupplierItemnumberEndpoint
				.getProductSpecificationsByMissingMandatoryData();
	}

	@Then("mandatory data missing for product specifications error is received")
	public void verifyBadRequestDueToMissingData() {
		logResponse("400 - Missing mandatory data.");
		Assert.assertEquals("Expected 400 is not recieved", 400, response.getStatusCode());
	}

	@When("Get the product specifications list with valid supplier empty product number")
	public void getProductSpecificationsWithValidSupplierEmptyProductNumber() {
		response = GetProductSpecificationsBySupplierItemnumberEndpoint.getProductSpecificationsByValidSupplierEmptyProductNumber();
	}

	@Then("product number for product specifications cannot be empty error is received")
	public void ProductNumberCannotBeEmptyForProductSpecificationsErrorIsReceived() {
		logResponse("400 - ProductNumberCannotBeEmpty");
		Assert.assertEquals("Expected 400 Error not Found", 400, response.getStatusCode());
	}

	@When("Get the product specifications list with empty supplier valid product number")
	public void getProductSpecificationsWithEmptySupplierValidProductNumber() {
		response = GetProductSpecificationsBySupplierItemnumberEndpoint.getProductSpecificationsByEmptySupplierValidProductNumber();
	}

	@Then("Supplier cannot be empty for product specifications error is received")
	public void SupplierCannotBeEmptyForProductSpecificationsErrorIsReceived() {
		logResponse("400 - SupplierCannotBeEmpty");
		Assert.assertEquals("Expected 400 Error not Found", 400, response.getStatusCode());
	}

	@When("Get the product specifications list with empty supplier empty product number")
	public void getProductSpecificationsWithEmptySupplierEmptyProductNumber() {
		response = GetProductSpecificationsBySupplierItemnumberEndpoint.getProductSpecificationsByEmptySupplierEmptyProductNumber();
	}

	@Then("Supplier and Product Number for Product Specifications cannot be empty error is received")
	public void SupplierAndProductNumberForProductSpecificationsCannotBeEmptyErrorIsReceived() {
		logResponse("400 - SupplierAndProductNumberCannotBeEmpty");
		Assert.assertEquals("Expected 400 Error not Found", 400, response.getStatusCode());
	}

	// 404 - invalid supplier, valid item number
	@When("Get the product specifications list with invalid supplier and valid item number")
	public void getProductSpecificationsWithInvalidSupplier() {
		response = GetProductSpecificationsBySupplierItemnumberEndpoint
				.getProductSpecificationsByInvalidSupplierValidItemNumber();
	}

	@Then("supplier and item number for specification is not found error is received")
	public void verifyNotFoundForInvalidSupplier() {
		logResponse("404 - Invalid supplier.");
		Assert.assertEquals("Expected 404 is not recieved", 404, response.getStatusCode());
	}

	// 404 - invalid supplier and item number
	@When("Get the product specifications list with invalid supplier and invalid item number")
	public void getProductSpecificationsWithInvalidSupplierAndItem() {
		response = GetProductSpecificationsBySupplierItemnumberEndpoint
				.getProductSpecificationsByInvalidSupplierInvalidItemNumber();
	}

	@Then("given supplier and item number for product specifications not found error is received")
	public void verifyNotFoundForInvalidSupplierAndItem() {
		logResponse("404 - Invalid supplier and item number.");
		Assert.assertEquals("Expected 404 is not recieved", 404, response.getStatusCode());
	}

	// 500 server error test (simulated)
	@When("Get the 500 serverdown error for product specifications by supplieritemnumber api")
	public void simulateServerError() {
		// Simulate server error - replace with real trigger/mocking in integration
		response = GetProductSpecificationsBySupplierItemnumberEndpoint
				.getProductSpecificationsBySupplierAndItemNumber();
	}

	@Then("verify 500 serverdown response for product specifications by supplieritemnumber api is received")
	public void verifyServerErrorResponse() {
		int status = response.getStatusCode();
		Assert.assertEquals("Expected HTTP 500 but got: " + status, 500, status);
	}
}
