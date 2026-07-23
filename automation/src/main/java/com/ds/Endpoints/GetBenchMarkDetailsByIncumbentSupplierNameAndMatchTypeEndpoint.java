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

public class GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint {
	private static Response response;
    private static final String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");

    /**
     * Sends GET request for Benchmark details using supplier and part number.
     */
    private static RestResponse sendRequest(String supplierKey, String matchtypeKey, boolean omitCallerHeader) {

        String supplier = ConfigFileReader.getProperty(supplierKey);
        String  matchtype= ConfigFileReader.getProperty(matchtypeKey);
        String queryParams = "?incumbentSupplierName=" + supplier + "&matchType=" + matchtype;
        RestAssured.baseURI = Constants.DS_BASE_URI_Benchmark;
        RequestSpecification request = RestAssured
                .given()
                .header("Content-Type", Constants.CONTENT_TYPE)
                .header("X-Correlation-Id", Constants.X_Correlation_Id)
                .header("Authorization", "Bearer " + token);

		if (!omitCallerHeader) {
			request.header("Application-Name", Constants.Application_Name);
		}

		response = request.get(DSRoute.getBenchMarkDetailsBySupplierNameMatchTypeRoute() + queryParams);
		return new RestResponse(response);
	}

    //To Get BenchMarkDetails By Incumbent SupplierName And MatchType.
	public static RestResponse getBenchMarkDetailsByIncumbentSupplierNameAndMatchType() {
		return sendRequest("incumbentsuppliername", "matchtype", false);
	}

	//To Get BenchMarkDetails By Invalid Incumbent SupplierName And MatchType.
	public static RestResponse getBenchMarkDetailsByInvalidIncumbentSupplierNameAndMatchType() {
		return sendRequest("invalidincumbentsuppliername", "matchtype", false);
	}

	//To Get BenchMarkDetails By Valid Incumbent SupplierName And InvalidMatchType.
	public static RestResponse getBenchMarkDetailsByValidIncumbentSupplierNameAndInvalidMatchType() {
		return sendRequest("incumbentsuppliername", "invalidmatchtype", false);
	}
	//To Get BenchMarkDetails By Invalid Incumbent SupplierName And Invalid MatchType.
	public static RestResponse getBenchMarkDetailsByInvalidIncumbentSupplierNameAndInvalidMatchType() {
		return sendRequest("invalidincumbentsuppliername", "invalidmatchtype", false);
	}
	//To Get BenchMarkDetails By Empty IncumbentSupplierName And Valid MatchType.
	public static RestResponse getBenchMarkDetailsByEmptyIncumbentSupplierNameAndValidMatchType() {
		return sendRequest("emptyincumbentsuppliername", "invalidmatchtype", false);
	}
	
	//To Get BenchMarkDetails By Valid IncumbentSupplierName And Empty MatchType.
	public static RestResponse getBenchMarkDetailsByValidIncumbentSupplierNameAndEmptyMatchType() {
		return sendRequest("incumbentsuppliername", "emptymatchtype", false);
	}
	
	//To Get BenchMarkDetails By Empty IncumbentSupplierName And Empty MatchType.
	public static RestResponse getBenchMarkDetailsByEmptyIncumbentSupplierNameAndEmptyMatchType() {
		return sendRequest("emptyincumbentsuppliername", "emptymatchtype", false);
	}
	
   //To Get BenchMarkDetails By MissingMandatory Data With IncumbentSupplierName And MatchType.
	public static RestResponse getBenchMarkDetailsByMissingMandatoryDataWithIncumbentSupplierNameAndMatchType() {
		return sendRequest("incumbentsuppliername", "matchtype", true);
	}

	//To Get BenchMarkDetails ListValues.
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

	//To Get Total Elements.
    public static int getTotalElements(RestResponse response) {
        JSONObject json = new JSONObject(response.getContent());
        return json.getJSONObject("result")
                   .getJSONObject("pagination")
                   .optInt("totalElements", 0); // Safe fallback to 0
    }

   //To Get Duplicate BenchmarkDetails ListValues.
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
