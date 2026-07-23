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

	public class GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint {
		private static Response response;
		static String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");
		/**
		 * Sends GET request for BenchmarkDetails with the given incumbent supplier name and Pa supplier name.
		 */
		private static RestResponse sendRequest(String incumbentsupplierKey, String pasupplierKey, boolean omitApplicationNameHeader) {
			String incumbentsupplier = ConfigFileReader.getProperty(incumbentsupplierKey);
			String paSupplier = ConfigFileReader.getProperty(pasupplierKey);
			String contextPath = "?incumbentSupplierName=" + incumbentsupplier + "&paSupplierName=" + paSupplier;

			RestAssured.baseURI = Constants.DS_BASE_URI_Benchmark;

			RequestSpecification request = RestAssured.given().header("Content-Type", Constants.CONTENT_TYPE)
					.header("X-Correlation-Id", Constants.X_Correlation_Id)
					.header("Authorization", "Bearer " + token);

			if (!omitApplicationNameHeader) {
				request.header("Application-Name", Constants.Application_Name);
			}

			response = request.get(DSRoute.getBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameRoute() + contextPath);
			return new RestResponse(response);
		}

		//To get BenchMark Details By Incumbent SupplierName And PaSupplierName.
		public static RestResponse getBenchMarkDetailsByIncumbentSupplierNameAndPaSupplierName() {
			return sendRequest("incumbentSupplierName", "pasuppliername", false);
		}

		//To get BenchMarkDetails By Invalid Incumbent SupplierName And PaSupplierName.
		public static RestResponse getBenchMarkDetailsByInvalidIncumbentSupplierNameAndPaSupplierName() {
			return sendRequest("invalidincumbentSupplierName", "pasuppliername", false);
		}

		//To get BenchMarkDetails By Valid Incumbent SupplierName And Invalid PaSupplierName.
		public static RestResponse getBenchMarkDetailsByValidIncumbentSupplierNameAndInvalidPaSupplierName() {
			return sendRequest("incumbentSupplierName", "invalidpasuppliername", false);
		}

		//To get BenchMarkDetails By Invalid Incumbent SupplierName And InvalidPaSupplierName.
		public static RestResponse getBenchMarkDetailsByInvalidIncumbentSupplierNameAndInvalidPaSupplierName() {
			return sendRequest("invalidincumbentSupplierName", "invalidpasuppliername", false);
		}

		//To get BenchMarkDetails By Empty IncumbentSupplierName And ValidPaSupplierName.
		public static RestResponse getBenchMarkDetailsByEmptyIncumbentSupplierNameAndValidPaSupplierName() {
			return sendRequest("emptyincumbentSupplierName", "pasuppliername", false);
		}
		
		//To get BenchMarkDetails By Valid IncumbentSupplierName And Empty PaSupplierName.
		public static RestResponse getBenchMarkDetailsByValidIncumbentSupplierNameAndEmptyPaSupplierName() {
			return sendRequest("incumbentSupplierName", "Emptypasuppliername", false);
		}
		
		//To get BenchMarkDetails By Empty IncumbentSupplierName And Empty PaSupplierName.
		public static RestResponse getBenchMarkDetailsByEmptyIncumbentSupplierNameAndEmptyPaSupplierName() {
			return sendRequest("emptyincumbentSupplierName", "Emptypasuppliername", false);
		}
		
		//To get BenchMarkDetails By Missing Mandatory Data With IncumbentSupplierName And PaSupplierName.
		public static RestResponse getBenchMarkDetailsByMissingMandatoryDataWithIncumbentSupplierNameAndPaSupplierName() {
			return sendRequest("incumbentSupplierName", "pasuppliername", true);
		}

		//To get BenchMarkDetails ListValues.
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

		//To get Total Elements.
	    public static int getTotalElements(RestResponse response) {
	        JSONObject json = new JSONObject(response.getContent());
	        return json.getJSONObject("result")
	                   .getJSONObject("pagination")
	                   .optInt("totalElements", 0); // Safe fallback to 0
	    }

	  //To get Duplicate BenchmarkDetailsListValues.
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


