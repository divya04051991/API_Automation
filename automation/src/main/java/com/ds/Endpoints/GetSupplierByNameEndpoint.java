package com.ds.Endpoints;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import org.json.JSONArray;
import org.json.JSONObject;

import com.ds.apiEngine.DSRoute;
import com.ds.apiEngine.RestResponse;
import com.ds.support.ConfigFileReader;
import com.ds.support.Constants;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetSupplierByNameEndpoint {

    private static String contextPath;
    static String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");
    // Helper to create request with default headers
    private static RequestSpecification createRequest(boolean includeCorrelationId) {
        RequestSpecification request = RestAssured.given()
                .header("Content-Type", Constants.CONTENT_TYPE)
                .header("Application-Name", Constants.Application_Name)
                .header("Authorization", "Bearer " + token);

        if (includeCorrelationId) {
            request.header("X-Correlation-Id", Constants.X_Correlation_Id);
        }

        return request;
    }

    // Generic method to fetch supplier by name
    private static RestResponse getSupplierByName(String name, boolean includeCorrelationId) {
        contextPath = "?name=" + ConfigFileReader.getProperty(name);
        RestAssured.baseURI = Constants.DS_BASE_URI;

        RequestSpecification request = createRequest(includeCorrelationId);
        Response response = request.get(DSRoute.getSupplierByNameRoute() + contextPath);
        return new RestResponse(response);
    }

    // Public API methods
    public static RestResponse getSuppliersByValidName() {
        return getSupplierByName("name", true);
    }

    public static RestResponse getSuppliersByInvalidName() {
        return getSupplierByName("invalidname", true);
    }

    public static RestResponse getSuppliersByMissingMandatoryData() {
        return getSupplierByName("name", false);
    }

    public static RestResponse getSuppliersByEmptySupplierName() {
    	return getSupplierByName("emptyname", true);
    };
    
    // Parse valid suppliers
    public static HashMap<String, HashMap<String, String>> getSupplierByNameListValues(RestResponse response) {
        HashMap<String, HashMap<String, String>> suppliersMap = new HashMap<>();
        JSONArray suppliersArray = parseSupplierArray(response);

        for (int i = 0; i < suppliersArray.length(); i++) {
            JSONObject supplier = suppliersArray.getJSONObject(i);
            String id = String.valueOf(supplier.getInt("id"));

            HashMap<String, String> data = new HashMap<>();
            data.put("id", id);
            data.put("paStandardizedName", supplier.optString("paStandardizedName", ""));
            data.put("paCategory", supplier.optString("paCategory", ""));
            data.put("zoominfoCompanyName", supplier.optString("zoominfoCompanyName", ""));
            data.put("companyCountry", supplier.optString("companyCountry", ""));

            suppliersMap.put(id, data);
        }

        return suppliersMap;
    }

    // Get duplicate suppliers
    public static HashMap<String, HashMap<String, String>> getDuplicateSupplierListValues(RestResponse response) {
        HashMap<String, HashMap<String, String>> duplicatesMap = new HashMap<>();
        JSONArray suppliersArray = parseSupplierArray(response);

        Set<String> seenIds = new HashSet<>();

        for (int i = 0; i < suppliersArray.length(); i++) {
            JSONObject supplier = suppliersArray.getJSONObject(i);
            String id = String.valueOf(supplier.getInt("id"));

            if (seenIds.contains(id)) {
                HashMap<String, String> supplierData = new HashMap<>();
                for (String key : supplier.keySet()) {
                    supplierData.put(key, supplier.get(key).toString());
                }
                duplicatesMap.put(id, supplierData);
            } else {
                seenIds.add(id);
            }
        }

        return duplicatesMap;
    }

    // Extract supplier array from response
    private static JSONArray parseSupplierArray(RestResponse response) {
        JSONObject json = new JSONObject(response.getContent());
        return json.getJSONObject("result")
                   .getJSONObject("data")
                   .getJSONArray("exactMatches");
    }

}
