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

public class GetBenchMarkdetailsByBenchMarkIdEndpoint {
	static String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");
    // === Request Sender ===
    private static RestResponse sendRequest(String benchmarkId, String correlationId) {
        String contextPath = "?benchmarkId=" + benchmarkId +
                "&pageNumber=" + ConfigFileReader.getProperty("pageNumber") +
                "&pageSize=" + ConfigFileReader.getProperty("pageSize");

        RestAssured.baseURI = Constants.DS_BASE_URI_Benchmark;

        RequestSpecification request = RestAssured.given()
                .header("Content-Type", Constants.CONTENT_TYPE)
                .header("X-Correlation-Id", correlationId)
                .header("Application-Name", Constants.Application_Name)
                .header("Authorization", "Bearer " + token);

        Response response = request.get(DSRoute.getBenchMarkDetailsByBenchMarkIdRoute() + contextPath);
        return new RestResponse(response);
    }

   // To get BenchMarkDetails By Valid BenchMarkId.

    public static RestResponse getBenchMarkDetailsByValidBenchMarkId() {
        return sendRequest(ConfigFileReader.getProperty("benchmarkId"), Constants.X_Correlation_Id);
    }

   // To get BenchMarkDetails By Invalid BenchMarkId.
    public static RestResponse getBenchMarkDetailsByInValidBenchMarkId() {
        return sendRequest(ConfigFileReader.getProperty("invalidbenchmarkId"), Constants.X_Correlation_Id);
    }

   // To get BenchMarkDetails By Empty BenchMarkId.
    public static RestResponse getBenchMarkDetailsByEmptyBenchMarkId() {
        return sendRequest(ConfigFileReader.getProperty("emptybenchmarkId"), Constants.X_Correlation_Id);
    }
    
   // To get BenchMarkDetails By MissingMandatory Data.
    public static RestResponse getBenchMarkDetailsByMissingMandatoryData() {
        return sendRequest(ConfigFileReader.getProperty("benchmarkId"), Constants.X_Correlation_Id1); // Missing correlation ID
    }

    
   // To get BenchMarkDetailsListValues.
    public static HashMap<String, HashMap<String, String>> getBenchMarkDetailsListValues(RestResponse response) {
        HashMap<String, HashMap<String, String>> result = new HashMap<>();
        JSONArray benchMarkArray = parseBenchmarkDetailArray(response);

        for (int i = 0; i < benchMarkArray.length(); i++) {
            JSONObject benchmarkDetails = benchMarkArray.getJSONObject(i);
            String benchmarkId = benchmarkDetails.optString("benchmarkId", ""); // Use benchmarkId as key

            HashMap<String, String> benchMarkData = new HashMap<>();
            benchMarkData.put("benchmarkId", benchmarkDetails.optString("benchmarkId", ""));
            benchMarkData.put("paProductDescription", benchmarkDetails.optString("paProductDescription", ""));
            benchMarkData.put("paSupplierName", benchmarkDetails.optString("paSupplierName", ""));
            benchMarkData.put("paPackPrice", String.valueOf(benchmarkDetails.optDouble("paPackPrice", 0.0)));
            benchMarkData.put("paSupplierPartNumber", benchmarkDetails.optString("paSupplierPartNumber", ""));
            benchMarkData.put("paProductCategory", benchmarkDetails.optString("paProductCategory", ""));
            benchMarkData.put("paProductSubCategory", benchmarkDetails.optString("paProductSubCategory", ""));
            benchMarkData.put("paSupplierManufacturerPartNumber", benchmarkDetails.optString("paSupplierManufacturerPartNumber", ""));
            benchMarkData.put("memberName", benchmarkDetails.optString("memberName", ""));
            benchMarkData.put("matchType", benchmarkDetails.optString("matchType", ""));

            result.put(benchmarkId + "_" + i, benchMarkData); // Avoid duplicate keys
        }

        return result;
    }

    // To get Total Elements.
    public static int getTotalElements(RestResponse response) {
        JSONObject json = new JSONObject(response.getContent());
        return json.getJSONObject("result")
                   .getJSONObject("pagination")
                   .optInt("totalElements", 0); 
    }

    // To get Duplicate BenchmarkDetails ListValues.
    public static HashMap<String, HashMap<String, String>> getDuplicateBenchmarkDetailsListValues(RestResponse response) {
        HashMap<String, HashMap<String, String>> duplicatesMap = new HashMap<>();
        JSONArray benchmarkDetailsArray = parseBenchmarkDetailArray(response);

        Set<String> seenKeys = new HashSet<>();

        for (int i = 0; i < benchmarkDetailsArray.length(); i++) {
            JSONObject benchmarkDetails = benchmarkDetailsArray.getJSONObject(i);

            // Construct a unique key to detect duplicates
            String key = benchmarkDetails.optString("benchmarkId", "") + "|" +
                         benchmarkDetails.optString("paSupplierPartNumber", "") + "|" +
                         benchmarkDetails.optString("paProductDescription", "");

            if (seenKeys.contains(key)) {
                HashMap<String, String> benchmarkDetailsData = new HashMap<>();
                for (String fieldKey : benchmarkDetails.keySet()) {
                    benchmarkDetailsData.put(fieldKey, benchmarkDetails.get(fieldKey).toString());
                }
                // Use a unique map key to avoid overwriting (e.g., key + "_dup_" + i)
                duplicatesMap.put(key + "_dup_" + i, benchmarkDetailsData);
            } else {
                seenKeys.add(key);
            }
        }

        return duplicatesMap;
    }

    // === Helper Method ===

    private static JSONArray parseBenchmarkDetailArray(RestResponse response) {
        JSONObject json = new JSONObject(response.getContent());
        return json.getJSONObject("result")
                   .getJSONObject("data")
                   .getJSONArray("exactMatches");
    }
}
