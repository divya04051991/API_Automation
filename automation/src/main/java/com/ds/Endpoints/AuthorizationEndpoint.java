
package com.ds.Endpoints;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.json.JSONArray;
import org.json.JSONObject;

import com.ds.apiEngine.RestResponse;

public class AuthorizationEndpoint {

	private static final String BASE_URL = "https://auth-service.orangesand-b2ec4b55.eastus2.azurecontainerapps.io";

	public static Response generateToken(String appName, String username, String password) {
		RestAssured.baseURI = BASE_URL;

		Response response = given().header("X-Correlation-Id", "12345").header("Content-Type", "application/json")
				.queryParam("Application-Name", appName).queryParam("username", username)
				.queryParam("password", password).when().post("/api/v1/auth/token").then().log().all().extract()
				.response();

		return response;
	}

	public static HashMap<String, String> extractTokenData(Response response) {
		HashMap<String, String> result = new HashMap<>();

		// Convert response body to JSON object
		JSONObject json = new JSONObject(response.getBody().asString());

		// Extract fields String appName = json.optString("application_name", null);
		String token = json.optString("token", null);

		// Store in result map result.put("application_name", appName);
		result.put("token", token);

		return result;
	}
}
