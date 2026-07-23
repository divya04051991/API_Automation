package com.ds.Endpoints;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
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

public class GetSupplierByCategoryEndpoint {
	static String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");
    // Generic method to build and execute the request
    private static RestResponse sendRequest(String categoryName, String correlationId) {
        String contextPath = "?categoryName=" + categoryName +
                "&pageNumber=" + ConfigFileReader.getProperty("pageNumber") +
                "&pageSize=" + ConfigFileReader.getProperty("pageSize");

        RestAssured.baseURI = Constants.DS_BASE_URI;

        RequestSpecification request = RestAssured.given()
                .header("Content-Type", Constants.CONTENT_TYPE)
                .header("X-Correlation-Id", correlationId)
                .header("Application-Name", Constants.Application_Name)
                .header("Authorization", "Bearer " + token);

        Response response = request.get(DSRoute.getSupplierByCategoryNameRoute() + contextPath);
        return new RestResponse(response);
    }

    // === Request Methods ===

    public static RestResponse getSuppliersByValidCategory() {
        return sendRequest(ConfigFileReader.getProperty("categoryName"), Constants.X_Correlation_Id);
    }

    public static RestResponse getSuppliersByInvalidCategory() {
        return sendRequest(ConfigFileReader.getProperty("invalidcategoryname"), Constants.X_Correlation_Id);
    }

    public static RestResponse getSuppliersByCategoryMissingMandatoryData() {
        return sendRequest(ConfigFileReader.getProperty("categoryName"), Constants.X_Correlation_Id1); // Missing correlation ID
    }
    
    public static RestResponse getSuppliersByEmptyCategoryName() {
    	return sendRequest(ConfigFileReader.getProperty("EmptyCategoryName"), Constants.X_Correlation_Id);	
    }

    // === Response Parsing ===

    public static HashMap<String, HashMap<String, String>> getSupplierListValues(RestResponse response) {
        HashMap<String, HashMap<String, String>> result = new HashMap<>();
        JSONObject json = new JSONObject(response.getContent());

        JSONArray suppliersArray = json.getJSONObject("result")
                .getJSONObject("data")
                .getJSONArray("exactMatches")
                .getJSONArray(0);

        for (int i = 0; i < suppliersArray.length(); i++) {
            JSONObject supplier = suppliersArray.getJSONObject(i);
            String id = String.valueOf(supplier.getInt("id"));

            HashMap<String, String> supplierData = new HashMap<>();
            supplierData.put("id", id);
            supplierData.put("paStandardizedName", supplier.optString("paStandardizedName", ""));
            supplierData.put("paCategory", supplier.optString("paCategory", ""));
            supplierData.put("zoominfoCompanyName", supplier.optString("zoominfoCompanyName", ""));
            supplierData.put("companyCountry", supplier.optString("companyCountry", ""));

            result.put(id, supplierData);
        }

        return result;
    }

    public static HashMap<String, HashMap<String, String>> getDuplicateSupplierListValues(RestResponse response) {
        HashMap<String, HashMap<String, String>> duplicates = new HashMap<>();
        Set<String> seenIds = new HashSet<>();

        JSONObject json = new JSONObject(response.getContent());
        JSONArray suppliersArray = json.getJSONObject("result")
                .getJSONObject("data")
                .getJSONArray("exactMatches")
                .getJSONArray(0);

        for (int i = 0; i < suppliersArray.length(); i++) {
            JSONObject supplier = suppliersArray.getJSONObject(i);
            String id = String.valueOf(supplier.getInt("id"));

            if (seenIds.contains(id)) {
                HashMap<String, String> supplierMap = new HashMap<>();
                for (String key : supplier.keySet()) {
                    supplierMap.put(key, supplier.get(key).toString());
                }
                duplicates.put(id, supplierMap);
            } else {
                seenIds.add(id);
            }
        }

        return duplicates;
    }

    public static int getTotalElements(RestResponse response) {
        JSONObject json = new JSONObject(response.getContent());
        return json.getJSONObject("result")
                   .getJSONObject("pagination")
                   .getInt("totalElements");
    }
}
