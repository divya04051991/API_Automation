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

public class GetProductDetailsBySkuEndpoint {

    private static final String BASE_URI = Constants.DS_BASE_URI_PRODUCT;
    static String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");

    private static Response makeRequest(String propertyName, boolean missingCorrelationId) {
        String contextPath = "?productNumber=" + ConfigFileReader.getProperty(propertyName)
                + "&pageNumber=" + ConfigFileReader.getProperty("pageNumber")
                + "&pageSize=" + ConfigFileReader.getProperty("pageSize");

        RestAssured.baseURI = BASE_URI;
        RequestSpecification request = RestAssured.given()
                .header("Content-Type", Constants.CONTENT_TYPE)
                .header("Application-Name", Constants.Application_Name)
                .header("Authorization", "Bearer " + token);

        String correlationId = missingCorrelationId ? Constants.X_Correlation_Id1 : Constants.X_Correlation_Id;
        request.header("X-Correlation-Id", correlationId);

        return request.get(DSRoute.getProductDetailsBySkuRoute() + contextPath);
    }

    // Valid Scenarios
    public static RestResponse getProductDetailsByProductNumberEqualToItemNumberExistInProductMasterProductMatch() {
        return new RestResponse(makeRequest("ProductNumberEqualToItemOrManufacturerNumberExistInProductMasterProductMatch", false));
    }

    public static RestResponse getProductDetailsByProductNumberEqualToManufacturerNumberExistInProductMasterProductMatch() {
        return new RestResponse(makeRequest("ManufacturerNumberEqualItemNumberInProductMasterProductMatch", false));
    }

    public static RestResponse getProductDetailsByProductNumberEqualToItemNumberExistInProductMasterButNotProductMatch() {
        return new RestResponse(makeRequest("ItemNumberExistInProductMasterButNotProductMatch", false));
    }

    public static RestResponse getProductDetailsByProductNumberEqualToManufacturerNumberExistInProductMasterButNotProductMatch() {
        return new RestResponse(makeRequest("ItemNumberEqualManufacturerNumberInProductMaster", false));
    }

    public static RestResponse getProductDetailsByProductNumberEqualToItemNumberExistInProductMatchButNotProductMaster() {
        return new RestResponse(makeRequest("ItemNumberExistInProductMatchButNotProductMaster", false));
    }

    public static RestResponse getProductDetailsByProductNumberEqualToManufacturerNumberExistInProductMatchButNotProductMaster() {
        return new RestResponse(makeRequest("ManufacturerNumberExistInProductMatchButNotProductMaster", false));
    }

    // Invalid Scenarios
    public static RestResponse getProductDetailsByItemOrManufacturerNumberNotExistInProductMasterProductMatch() {
        return new RestResponse(makeRequest("ItemOrManufacturerNumberNotExistInProductMasterProductMatch", false));
    }

    public static RestResponse getProductDetailsByItemOrManufacturerNumberExistInProductMatchButNotInProductMasterNMatchedSupplierPartNumberNotExistInProductMaster() {
        return new RestResponse(makeRequest("ItemOrManufacturerNumberExistInProductMatchButNotInProductMasterNMatchedSupplierPartNumberNotExistInProductMaster", false));
    }

    public static RestResponse getProductDetailsByItemOrManufacturerNumberNotinMasterMatchDirectlyEqualToMatchedSupplierPartNumberNotExistInProductMaster() {
        return new RestResponse(makeRequest("ItemOrManufacturerNumberNotinMasterMatchDirectlyEqualToMatchedSupplierPartNumberNotExistInProductMaster", false));
    }

    //Missing Mandatory Data
    public static RestResponse getProductDetailsByMissingMandatoryData() {
        return new RestResponse(makeRequest("manufacturernumber", true));
    }

    public static RestResponse getProductDetailsByEmptyProductNumber() {
        return new RestResponse(makeRequest("emptyproductnumber", true));
    }

    // Extract Product Details.
    public static HashMap<String, HashMap<String, String>> getProductDetailsListValues(RestResponse response) {

        HashMap<String, HashMap<String, String>> result = new HashMap<>();

        JSONObject json = new JSONObject(response.getContent());
        JSONObject dataObj = json.optJSONObject("result").optJSONObject("data");
        JSONArray productArray = dataObj.optJSONArray("products");

        for (int i = 0; i < productArray.length(); i++) {

            JSONObject product = productArray.getJSONObject(i);
            HashMap<String, String> productData = new HashMap<>();

            productData.put("supplier", product.optString("supplier", ""));
            productData.put("itemNumber", product.optString("itemNumber", ""));
            productData.put("manufacturerName", product.optString("manufacturerName", ""));
            productData.put("manufacturerNumber", product.optString("manufacturerNumber", ""));
            productData.put("mainCategory", product.optString("mainCategory", ""));
            productData.put("subCategory", product.optString("subCategory", ""));
            productData.put("brand", product.optString("brand", ""));
            productData.put("productName", product.optString("productName", ""));
            productData.put("description", product.optString("description", ""));
            productData.put("effectiveDate", product.optString("effectiveDate", ""));
            productData.put("productSource", product.optString("productSource", ""));
            productData.put("matchField", product.optString("matchField", ""));
            productData.put("unspsc", product.optString("unspsc", ""));
            productData.put("upc", product.optString("upc", ""));

            // Key for map (avoid duplicates)
            String key = product.optString("itemNumber", "product_" + i);
            result.put(key + "_" + i, productData);
        }

        return result;
    }

    // Extract Duplicate Products
    public static HashMap<String, HashMap<String, String>> getDuplicateProductListValues(RestResponse response) {

        HashMap<String, HashMap<String, String>> duplicatesMap = new HashMap<>();
        Set<String> seenIds = new HashSet<>();

        JSONObject json = new JSONObject(response.getContent());
        JSONObject dataObj = json.optJSONObject("result").optJSONObject("data");
        JSONArray productArray = dataObj.optJSONArray("products");

        for (int i = 0; i < productArray.length(); i++) {

            JSONObject product = productArray.getJSONObject(i);
            String id = String.valueOf(product.optInt("id", -1));

            if (seenIds.contains(id)) {

                HashMap<String, String> duplicateData = new HashMap<>();
                for (String key : product.keySet()) {
                    duplicateData.put(key, product.optString(key, ""));
                }

                duplicatesMap.put(id, duplicateData);

            } else {
                seenIds.add(id);
            }
        }

        return duplicatesMap;
    }
}
