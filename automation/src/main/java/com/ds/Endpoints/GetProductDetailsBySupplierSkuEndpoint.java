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

public class GetProductDetailsBySupplierSkuEndpoint {

    private static Response response;
    static String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");

    // ========================================================================
    // Core request method
    // ========================================================================
    private static RestResponse sendRequest(String productNumberKey, String supplierKey, boolean includeCorrelationId) {

        String productNumber = ConfigFileReader.getProperty(productNumberKey);
        String supplier = ConfigFileReader.getProperty(supplierKey);

        // Build query params correctly
        String queryParams =
                "?supplier=" + supplier +
                "&productNumber=" + productNumber +
                "&pageNumber=" + ConfigFileReader.getProperty("pageNumber") +
                "&pageSize=" + ConfigFileReader.getProperty("pageSize");

        RestAssured.baseURI = Constants.DS_BASE_URI_PRODUCT;

        RequestSpecification request = RestAssured
                .given()
                .header("Content-Type", Constants.CONTENT_TYPE)
                .header("Authorization", "Bearer " + token)
                .header("Application-Name", Constants.Application_Name);

        if (includeCorrelationId) {
            request.header("X-Correlation-Id", Constants.X_Correlation_Id);
        }

        // FIX: contextPath removed because it was never set
        response = request.get(DSRoute.getProductDetailsBySupplierNameandProdNoRoute() + queryParams);

        return new RestResponse(response);
    }

    // ========================================================================
    // VALID SCENARIOS
    // ========================================================================
    public static RestResponse getProductDetailsByProductNumberEqualToItemNumberAndSupplierExistInProductMasterProductMatch() {
        return sendRequest("ProductNumberEqualToItemOrManufacturerNumberExistInProductMasterProductMatch", "supplier", true);
    }

    public static RestResponse getProductDetailsByProductNumberEqualToManufacturerNumberAndSupplierExistInProductMasterProductMatch() {
        return sendRequest("ManufacturerNumberEqualItemNumberInProductMasterProductMatch", "supplier", true);
    }

    public static RestResponse getProductDetailsByProductNumberEqualToItemNumberAndSupplierExistInProductMasterButNotProductMatch() {
        return sendRequest("ItemNumberExistInProductMasterButNotProductMatch", "supplier", true);
    }

    public static RestResponse getProductDetailsByProductNumberEqualToManufacturerNumberAndSupplierExistInProductMasterButNotProductMatch() {
        return sendRequest("ItemNumberEqualManufacturerNumberInProductMaster", "supplier", true);
    }

    public static RestResponse getProductDetailsByProductNumberEqualToItemNumberAndSupplierExistInProductMatchButNotProductMaster() {
        return sendRequest("ItemNumberExistInProductMatchButNotProductMaster", "supplier", true);
    }

    public static RestResponse getProductDetailsByProductNumberEqualToManufacturerNumberAndSupplierExistInProductMatchButNotProductMaster() {
        return sendRequest("ManufacturerNumberExistInProductMatchButNotProductMaster", "supplier", true);
    }

    // ========================================================================
    // INVALID SCENARIOS
    // ========================================================================
    public static RestResponse getProductDetailsByItemOrManufacturerNumberAndSupplierNotExistInProductMasterProductMatch() {
        return sendRequest("ItemOrManufacturerNumberNotExistInProductMasterProductMatch", "supplier", true);
    }

    public static RestResponse getProductDetailsByItemOrManufacturerNumberAndSupplierExistInProductMatchButNotInProductMasterNMatchedSupplierPartNumberNotExistInProductMaster() {
        return sendRequest(
                "ItemOrManufacturerNumberExistInProductMatchButNotInProductMasterNMatchedSupplierPartNumberNotExistInProductMaster",
                "supplier", true
        );
    }

    public static RestResponse getProductDetailsByItemOrManufacturerNumberExistButNotSupplierInProductMasterProductMatch() {
        return sendRequest("ItemOrManufacturerNumberExistButNotSupplierInProductMasterProductMatch", "invalidsupplier", true);
    }

    // ========================================================================
    // MISSING / EMPTY MANDATORY DATA
    // ========================================================================
    public static RestResponse getProductDetailsByMissingMandatoryData() {
        return sendRequest("manufacturernumber", "supplier", false);
    }

    public static RestResponse getProductDetailsByEmptyProductNumber() {
        return sendRequest("emptyproductnumber", "supplier", true);
    }

    public static RestResponse getProductDetailsByEmptySupplier() {
        return sendRequest("productnumber", "emptysupplier", true);
    }

    public static RestResponse getProductDetailsByEmptyProductNumberSupplier() {
        return sendRequest("emptyproductnumber", "emptysupplier", true);
    }

 // ✅ Extract Product Details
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

    // ❌ Extract Duplicate Products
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
