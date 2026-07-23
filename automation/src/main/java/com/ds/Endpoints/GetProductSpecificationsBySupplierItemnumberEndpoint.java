package com.ds.Endpoints;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.json.JSONObject;

import com.ds.apiEngine.DSRoute;
import com.ds.apiEngine.RestResponse;
import com.ds.support.ConfigFileReader;
import com.ds.support.Constants;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetProductSpecificationsBySupplierItemnumberEndpoint {

	private static Response response;
	static String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");
	/**
	 * Sends GET request for product specifications with the given supplier and item
	 * number.
	 */
	private static RestResponse sendRequest(String supplierKey, String itemNumberKey, boolean omitCallerHeader) {
		String supplier = ConfigFileReader.getProperty(supplierKey);
		String itemNumber = ConfigFileReader.getProperty(itemNumberKey);
		String contextPath = "?supplier=" + supplier + "&itemNumber=" + itemNumber;

		RestAssured.baseURI = Constants.DS_BASE_URI_PRODUCT;

		RequestSpecification request = RestAssured.given().header("Content-Type", Constants.CONTENT_TYPE)
				.header("X-Correlation-Id", Constants.X_Correlation_Id)
				.header("Authorization", "Bearer " + token);

		if (!omitCallerHeader) {
			request.header("Application-Name", Constants.Application_Name);
		}

		response = request.get(DSRoute.getProductSpecificationsBySupplierItemRoute() + contextPath);
		return new RestResponse(response);
	}

	public static RestResponse getProductSpecificationsBySupplierAndItemNumber() {
		return sendRequest("supplier", "itemnumber", false);
	}

	public static RestResponse getProductSpecificationsByInvalidSupplierValidItemNumber() {
		return sendRequest("invalidsupplier", "itemnumber", false);
	}

	public static RestResponse getProductSpecificationsByValidSupplierInvalidItemNumber() {
		return sendRequest("supplier", "invaliditemnumber", false);
	}

	public static RestResponse getProductSpecificationsByInvalidSupplierInvalidItemNumber() {
		return sendRequest("invalidsupplier", "invaliditemnumber", false);
	}

	public static RestResponse getProductSpecificationsByMissingMandatoryData() {
		// Simulate missing mandatory data by omitting "caller" header
		return sendRequest("supplier", "itemnumber", true);
	}

	
	public static RestResponse getProductSpecificationsByValidSupplierEmptyProductNumber() {
		return sendRequest("validsupplier", "emptyproductnumber", false);
	}
	
	public static RestResponse getProductSpecificationsByEmptySupplierValidProductNumber() {
		return sendRequest("emptysupplier", "validproductnumber", false);
	}
	
	public static RestResponse getProductSpecificationsByEmptySupplierEmptyProductNumber() {
		return sendRequest("emptysupplier", "emptyproductnumber", false);
	}
	public static Set<String> getProductSpecificationAttributeKeys(RestResponse response) {
	    JSONObject root = new JSONObject(response.getContent());

	    if (!root.has("productSpecificationData")) {
	        throw new IllegalArgumentException("Missing 'productSpecificationData' in response");
	    }

	    JSONObject productSpecs = root.getJSONObject("productSpecificationData");
	    return productSpecs.keySet(); // returns Set<String> of keys
	}
}
