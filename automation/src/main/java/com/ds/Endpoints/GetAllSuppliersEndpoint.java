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

public class GetAllSuppliersEndpoint {
    private static String contextPath;
    static String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");
    //request creation method 
    private static RequestSpecification createRequest(boolean includeAuth, boolean includeCorrelationId) {
        RequestSpecification request = RestAssured.given()
            .header("Content-Type", Constants.CONTENT_TYPE)
            .header("Application-Name", Constants.Application_Name);

        if (includeCorrelationId) {
            request.header("X-Correlation-Id", Constants.X_Correlation_Id);
        }

        if (includeAuth) {
            request.header("Authorization", "Bearer " + token);
        }
        System.out.println("Authorization header: Bearer " + token);
        return request;
    }

    // To perform get request.
    private static RestResponse performGetRequest(String route, boolean includeAuth, boolean includeCorrelationId, String pageNumber, String pageSize) {
        RestAssured.baseURI = Constants.DS_BASE_URI;
        contextPath = "?pageNumber=" + ConfigFileReader.getProperty(pageNumber)
                    + "&pageSize=" + ConfigFileReader.getProperty(pageSize);

        Response response = createRequest(includeAuth, includeCorrelationId).get(route + contextPath);
        return new RestResponse(response);
    }

    // 
    private static RestResponse performGetRequest(String route, boolean includeAuth, String pageNumber, String pageSize) {
        return performGetRequest(route, includeAuth, true, pageNumber, pageSize);
    }

    // ================== Public Methods ===================

    // 200 OK request
    public static RestResponse getSuppliersList() {
        return performGetRequest(DSRoute.getAllSuppliersRoute(), true, "pageNumber", "pageSize");
    }

    // Invalid route (simulate 404)
    public static RestResponse getSuppliersListWithInvalidRequest() {
        return performGetRequest(DSRoute.getAllSuppliersInvalidRoute(), true, "pageNumber", "pageSize");
    }

    
    // 400 - Missing X-Correlation-Id
    public static RestResponse getSuppliersListWithoutCorrelationId() {
        return performGetRequest(DSRoute.getAllSuppliersRoute(), true, false, "pageNumber", "pageSize");
    }

    // ================== JSON Extraction Methods ===================

    public static HashMap<String, HashMap<String, String>> getSupplierListValues(RestResponse response) {
        HashMap<String, HashMap<String, String>> suppliersMap = new HashMap<>();
        JSONArray suppliersArray = getSuppliersArray(response);

        for (int i = 0; i < suppliersArray.length(); i++) {
            JSONObject supplier = suppliersArray.getJSONObject(i);
            String id = String.valueOf(supplier.getInt("id"));

            HashMap<String, String> data = new HashMap<>();
            data.put("id", id);
            data.put("paStandardizedName", supplier.optString("paStandardizedName", ""));
            data.put("paCategory", supplier.optString("paCategory", ""));

            suppliersMap.put(id, data);
        }

        return suppliersMap;
    }

    // To get DuplicateSupplierListValues.
    
    public static HashMap<String, HashMap<String, String>> getDuplicateSupplierListValues(RestResponse response) {
        HashMap<String, HashMap<String, String>> duplicatesMap = new HashMap<>();
        JSONArray suppliersArray = getSuppliersArray(response);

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

    //To get total elements.
    private static JSONArray getSuppliersArray(RestResponse response) {
        JSONObject json = new JSONObject(response.getContent());
        return json.getJSONObject("result")
                   .getJSONObject("data")
                   .getJSONArray("exactMatches")
                   .getJSONArray(0);
    }

    public static int getTotalElements(RestResponse response) {
        JSONObject json = new JSONObject(response.getContent());
        JSONObject result = json.getJSONObject("result");
        JSONObject pagination = result.getJSONObject("pagination");
        return pagination.getInt("totalElements");
    }
}
