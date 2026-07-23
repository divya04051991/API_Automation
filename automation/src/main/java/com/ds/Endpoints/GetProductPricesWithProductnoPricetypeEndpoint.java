package com.ds.Endpoints;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import com.ds.apiEngine.DSRoute;
import com.ds.apiEngine.RestResponse;
import com.ds.support.ConfigFileReader;
import com.ds.support.Constants;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetProductPricesWithProductnoPricetypeEndpoint {
	static String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");
    private static Response getProductPricesBy(String productNumberKey, String priceTypeKey) {
        String productNumber = ConfigFileReader.getProperty(productNumberKey);
        String priceType = ConfigFileReader.getProperty(priceTypeKey);

        String contextPath = "?productNumber=" + productNumber + "&priceType=" + priceType;

        RestAssured.baseURI = Constants.DS_BASE_URI_PRICING;
        RequestSpecification request = RestAssured.given()
            .header("Content-Type", Constants.CONTENT_TYPE)
            .header("X-Correlation-Id", Constants.X_Correlation_Id)
            .header("Application-Name", Constants.Application_Name)
            .header("Authorization", "Bearer " + token);

        return request.get(DSRoute.getProductPricesBySkuRoute() + contextPath);
    }

    // Wrapper methods for various test cases
    public static RestResponse getProductPricesByItemnumberAndPriceType() {
        return new RestResponse(getProductPricesBy("itemnumber", "priceType"));
    }

    public static RestResponse getProductPricesByManufacturernumberAndPriceType() {
        return new RestResponse(getProductPricesBy("manufacturernumber", "priceType"));
    }

    public static RestResponse getProductPricesByInvalidItemnumberAndValidPriceType() {
        return new RestResponse(getProductPricesBy("invaliditemnumber", "priceType"));
    }

    public static RestResponse getProductPricesByInvalidManufacturernumberAndValidPriceType() {
        return new RestResponse(getProductPricesBy("invalidmanufacturernumber", "priceType"));
    }

    public static RestResponse getProductPricesByInvalidProductnumberAndInvalidPriceType() {
        return new RestResponse(getProductPricesBy("invalidproductNumber", "invalidpriceType"));
    }

    public static RestResponse getProductPricesByValidItemnumberAndInvalidPriceType() {
        return new RestResponse(getProductPricesBy("itemnumber", "invalidpriceType"));
    }

    public static RestResponse getProductPricesByValidManufacturernumberAndInvalidPriceType() {
        return new RestResponse(getProductPricesBy("manufacturernumber", "invalidpriceType"));
    }

    public static RestResponse getProductPricesByMissingMandatoryData() {
        // Assuming missing mandatory data means sending empty or null values
        RestAssured.baseURI = Constants.DS_BASE_URI_PRICING;
        RequestSpecification request = RestAssured.given()
            .header("Content-Type", Constants.CONTENT_TYPE)
            .header("X-Correlation-Id", Constants.X_Correlation_Id1)
            .header("Application-Name", Constants.Application_Name)  // Fixed header key from "" to "caller"
            .header("Authorization", "Bearer " + token);
        // Sending request without query parameters or with invalid ones simulates missing data
        Response response = request.get(DSRoute.getProductPricesBySkuRoute());
        return new RestResponse(response);
    }

    // Parsing the response to map
    public static List<Map<String, String>> getProductPriceList(RestResponse response) {
        List<Map<String, String>> priceList = new ArrayList<>();

        JSONObject root = new JSONObject(response.getContent());
        JSONArray exactMatches = root
                .getJSONObject("result")
                .getJSONObject("data")
                .getJSONArray("exactMatches");

        for (int i = 0; i < exactMatches.length(); i++) {
            JSONObject match = exactMatches.getJSONObject(i);
            Map<String, String> productData = new HashMap<>();

            productData.put("supplier", match.optString("supplier", ""));
            productData.put("itemNumber", match.optString("itemNumber", ""));
            productData.put("manufacturerName", match.optString("manufacturerName", ""));
            productData.put("manufacturerNumber", match.optString("manufacturerNumber", ""));
            productData.put("mainCategory", match.optString("mainCategory", ""));
            productData.put("subCategory", match.optString("subCategory", ""));
            productData.put("brand", match.optString("brand", ""));
            productData.put("productName", match.optString("productName", ""));
            productData.put("description", match.optString("description", ""));
            productData.put("priceEffectiveDate", match.optString("priceEffectiveDate", ""));
            productData.put("productSource", match.optString("productSource", ""));
            productData.put("price", String.valueOf(match.optDouble("price", 0.0)));
            productData.put("priceType", match.optString("priceType", ""));
            productData.put("pricingSource", match.optString("pricingSource", ""));
            productData.put("uom", match.optString("uom", ""));
            productData.put("qtyPerUom", match.optString("qtyPerUom", ""));
            productData.put("orderQtyNotes", match.optString("orderQtyNotes", ""));
            productData.put("matchField", match.optString("matchField", ""));

            priceList.add(productData);
    }
		return priceList;

    }
}
