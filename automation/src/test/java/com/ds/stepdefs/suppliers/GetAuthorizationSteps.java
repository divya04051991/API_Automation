
package com.ds.stepdefs.suppliers;

import static org.junit.Assert.assertTrue;

import java.util.HashMap;

import org.junit.Assert;

import com.ds.Endpoints.AuthorizationEndpoint;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class GetAuthorizationSteps {

	public static Scenario scenario;
	private static Response response;
	private static Status statusCode;
	private static String generatedToken;
	private static HashMap<String, String> tokenData;

	@Before
	public void beforeScenario(Scenario scenario) {
		GetAuthorizationSteps.scenario = scenario;
	}

	// ✅ 200 - Success Scenario for DSSI

	@When("Generate token for DSSI application")
	public void generateTokenForDSSI() {
		response = AuthorizationEndpoint.generateToken("DSSI", "dssiUser", "dssi@123!");
	}

	@Then("DSSI token is successfully generated")
	public void verifyDSSITokenGenerated() {
		scenario.log("Status Code: " + response.getStatusCode());
		scenario.log("Response Body: " + response.getBody().asString());
		Assert.assertEquals("Expected 200 OK", 200, response.getStatusCode());

		tokenData = AuthorizationEndpoint.extractTokenData(response);
		assertTrue("Response must contain token", tokenData.get("token") != null);
		Assert.assertEquals("Application name mismatch", "DSSI", tokenData.get("application_name"));

		generatedToken = tokenData.get("token");
		scenario.log("✅ Application Name: " + tokenData.get("application_name"));
		scenario.log("✅ Generated Token: " + generatedToken);
	}

	// ✅ 200 - Success Scenario for IAM

	@When("Generate token for IAM application")
	public void generateTokenForIAM() {
		response = AuthorizationEndpoint.generateToken("IAM", "iamUser", "iamPass");
	}

	@Then("IAM token is successfully generated")
	public void verifyIAMTokenGenerated() {
		scenario.log("Status Code: " + response.getStatusCode());
		scenario.log("Response Body: " + response.getBody().asString());
		Assert.assertEquals("Expected 200 OK", 200, response.getStatusCode());

		tokenData = AuthorizationEndpoint.extractTokenData(response);
		assertTrue("Response must contain token", tokenData.get("token") != null);
		Assert.assertEquals("Application name mismatch", "IAM", tokenData.get("application_name"));

		generatedToken = tokenData.get("token");
		scenario.log("✅ Application Name: " + tokenData.get("application_name"));
		scenario.log("✅ Generated Token: " + generatedToken);
	}

	// ✅ 200 - Success Scenario for ProductAnalytics

	@When("Generate token for ProductAnalytics application")
	public void generateTokenForProductAnalytics() {
		response = AuthorizationEndpoint.generateToken("ProductAnalytics", "paUser", "paPass");
	}

	@Then("ProductAnalytics token is successfully generated")
	public void verifyProductAnalyticsTokenGenerated() {
		scenario.log("Status Code: " + response.getStatusCode());
		scenario.log("Response Body: " + response.getBody().asString());
		Assert.assertEquals("Expected 200 OK", 200, response.getStatusCode());

		tokenData = AuthorizationEndpoint.extractTokenData(response);
		assertTrue("Response must contain token", tokenData.get("token") != null);
		Assert.assertEquals("Application name mismatch", "ProductAnalytics", tokenData.get("application_name"));

		generatedToken = tokenData.get("token");
		scenario.log("✅ Application Name: " + tokenData.get("application_name"));
		scenario.log("✅ Generated Token: " + generatedToken);
	}

	// ❌ 400 - Missing mandatory fields

	@When("Generate token request with missing mandatory fields")
	public void generateTokenWithMissingFields() {
		response = AuthorizationEndpoint.generateToken("DSSI", "", "");
	}

	@Then("Bad request error for token generation is received")
	public void verifyBadRequestError() {
		scenario.log("Status Code: " + response.getStatusCode());
		scenario.log("Response Body: " + response.getBody().asString());
		Assert.assertEquals("Expected 400 Bad Request", 400, response.getStatusCode());
	}

	// ❌ 401 - Invalid credentials

	@When("Generate token request with invalid credentials")
	public void generateTokenWithInvalidCredentials() {
		response = AuthorizationEndpoint.generateToken("DSSI", "invalidUser", "wrongPass");
	}

	@Then("Unauthorized error for token generation is received")
	public void verifyUnauthorizedError() {
		scenario.log("Status Code: " + response.getStatusCode());
		scenario.log("Response Body: " + response.getBody().asString());
		Assert.assertEquals("Expected 401 Unauthorized", 401, response.getStatusCode());
	}

	// ❌ 500 - Internal server error

	@When("Generate token and internal server error occurs")
	public void generateTokenServerError() {
		response = AuthorizationEndpoint.generateToken("DSSI", "dssiUser", "dssi@123!");
	}

	@Then("Internal server error for token generation is received")
	public void verifyInternalServerError() {
		scenario.log("Status Code: " + response.getStatusCode());
		scenario.log("Response Body: " + response.getBody().asString());
		Assert.assertEquals("Expected 500 Internal Server Error", 500, response.getStatusCode());
	}
}
