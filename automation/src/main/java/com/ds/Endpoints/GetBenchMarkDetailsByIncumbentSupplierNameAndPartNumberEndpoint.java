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

public class GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint {

    private static Response response;
    private static final String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");

    /**
     * Sends GET request for Benchmark details using supplier and part number.
     */
    private static RestResponse sendRequest(String supplierKey, String partnumberKey, boolean omitCallerHeader) {

        String supplier = ConfigFileReader.getProperty(supplierKey);
        String partNumber = ConfigFileReader.getProperty(partnumberKey);
        String queryParams = "?incumbentSupplierName=" + supplier + "&incumbentSupplierPartNumber=" + partNumber;
        RestAssured.baseURI = Constants.DS_BASE_URI_Benchmark;
        RequestSpecification request = RestAssured
                .given()
                .header("Content-Type", Constants.CONTENT_TYPE)
                .header("X-Correlation-Id", Constants.X_Correlation_Id)
                .header("Authorization", "Bearer " + token);

        // Optional caller header
        if (!omitCallerHeader) {
            request.header("Application-Name", Constants.Application_Name);
        }

        response = request.get(DSRoute.getBenchMarkDetailsByIncumbentSupplierNamePartNumberRoute() + queryParams);
        return new RestResponse(response);
    }

    // === Public GET methods ===

    public static RestResponse getBenchMarkDetailsByIncumbentSupplierNameAndPartNumber() {
        return sendRequest("incumbentsuppliername", "partnumber", false);
    }

    public static RestResponse getBenchMarkDetailsByInvalidIncumbentSupplierNameAndValidPartNumber() {
        return sendRequest("invalidincumbentsuppliername", "partnumber", false);
    }

    public static RestResponse getBenchMarkDetailsByValidIncumbentSupplierNameAndInvalidPartNumber() {
        return sendRequest("incumbentsuppliername", "invalidpartnumber", false);
    }

    public static RestResponse getBenchMarkDetailsByInvalidIncumbentSupplierNameAndInvalidPartNumber() {
        return sendRequest("invalidincumbentsuppliername", "invalidpartnumber", false);
    }

    public static RestResponse getBenchMarkDetailsByEmptyIncumbentSupplierNameAndValidPartNumber() {
        return sendRequest("emptyincumbentsuppliername", "partnumber", false);
    }

    public static RestResponse getBenchMarkDetailsByValidIncumbentSupplierNameAndEmptyPartNumber() {
        return sendRequest("incumbentsuppliername", "emptypartnumber", false);
    }

    public static RestResponse getBenchMarkDetailsByEmptyIncumbentSupplierNameAndEmptyPartNumber() {
        return sendRequest("emptyincumbentsuppliername", "emptypartnumber", false);
    }

    public static RestResponse getBenchMarkDetailsByMissingMandatoryDataWithIncumbentSupplierNameAndPartNumber() {
        return sendRequest("incumbentsuppliername", "partnumber", true);
    }

    // === Response parsing logic ===

    public static HashMap<String, HashMap<String, String>> getBenchMarkDetailsListValues(RestResponse response) {

        HashMap<String, HashMap<String, String>> result = new HashMap<>();
        JSONArray benchMarkArray = parseBenchmarkDetailArray(response);

        for (int i = 0; i < benchMarkArray.length(); i++) {

            JSONObject benchmarkDetails = benchMarkArray.getJSONObject(i);
            String benchmarkId = benchmarkDetails.optString("benchmarkId", "");

            HashMap<String, String> detailsMap = new HashMap<>();
            detailsMap.put("benchmarkId", benchmarkId);
            detailsMap.put("paProductDescription", benchmarkDetails.optString("paProductDescription", ""));
            detailsMap.put("paSupplierName", benchmarkDetails.optString("paSupplierName", ""));
            detailsMap.put("paPackPrice", String.valueOf(benchmarkDetails.optDouble("paPackPrice", 0.0)));
            detailsMap.put("paSupplierPartNumber", benchmarkDetails.optString("paSupplierPartNumber", ""));
            detailsMap.put("paProductCategory", benchmarkDetails.optString("paProductCategory", ""));
            detailsMap.put("paProductSubCategory", benchmarkDetails.optString("paProductSubCategory", ""));
            detailsMap.put("paSupplierManufacturerPartNumber", benchmarkDetails.optString("paSupplierManufacturerPartNumber", ""));
            detailsMap.put("memberName", benchmarkDetails.optString("memberName", ""));
            detailsMap.put("matchType", benchmarkDetails.optString("matchType", ""));

            result.put(benchmarkId + "_" + i, detailsMap);
        }

        return result;
    }

    //To get total elements.
    public static int getTotalElements(RestResponse response) {
        JSONObject json = new JSONObject(response.getContent());
        return json
                .getJSONObject("result")
                .getJSONObject("pagination")
                .optInt("totalElements", 0);
    }

    //To get Duplicate BenchmarkDetails ListValues.
    public static HashMap<String, HashMap<String, String>> getDuplicateBenchmarkDetailsListValues(RestResponse response) {

        HashMap<String, HashMap<String, String>> duplicates = new HashMap<>();
        JSONArray benchmarkArray = parseBenchmarkDetailArray(response);

        Set<String> seenKeys = new HashSet<>();

        for (int i = 0; i < benchmarkArray.length(); i++) {

            JSONObject benchmark = benchmarkArray.getJSONObject(i);

            String key = benchmark.optString("benchmarkId", "") + "|" +
                         benchmark.optString("paSupplierPartNumber", "") + "|" +
                         benchmark.optString("paProductDescription", "");

            if (seenKeys.contains(key)) {
                HashMap<String, String> duplicateValues = new HashMap<>();
                for (String field : benchmark.keySet()) {
                    duplicateValues.put(field, benchmark.get(field).toString());
                }
                duplicates.put(key + "_dup_" + i, duplicateValues);
            } else {
                seenKeys.add(key);
            }
        }

        return duplicates;
    }

    // === Helper ===

    private static JSONArray parseBenchmarkDetailArray(RestResponse response) {
        JSONObject json = new JSONObject(response.getContent());
        return json
                .getJSONObject("result")
                .getJSONObject("data")
                .optJSONArray("exactMatches");
    }
}
