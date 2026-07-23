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

public class GetProductDetailsByItemNumberAndMatchTypeEndpoint {

    private static final String BASE_URI = Constants.DS_BASE_URI_PRODUCT;
    static String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");

    private static Response sendRequest(String itemnumberKey, String matchtypeKey, boolean missingMandatoryData) {

        String pageNumber = ConfigFileReader.getProperty("pageNumber");
        String pageSize = ConfigFileReader.getProperty("pageSize");

        String itemNumber = ConfigFileReader.getProperty(itemnumberKey);
        String matchType = ConfigFileReader.getProperty(matchtypeKey);

        itemNumber = (itemNumber == null ? "" : itemNumber.trim());
        matchType = (matchType == null ? "" : matchType.trim());

        String contextPath = "?itemNumber=" + itemNumber + "&matchType=" + matchType
                + "&pageNumber=" + pageNumber + "&pageSize=" + pageSize;

        RequestSpecification request = RestAssured.given().baseUri(BASE_URI);

        request.header("Content-Type", Constants.CONTENT_TYPE)
                .header("X-Correlation-Id",
                        missingMandatoryData ? Constants.X_Correlation_Id1 : Constants.X_Correlation_Id)
                .header("Application-Name", Constants.Application_Name)
                .header("Authorization", "Bearer " + token);

        return request.get(DSRoute.getProductDetailsByItemnumberandMatchtypeRoute() + contextPath);
    }

    // POSITIVE SCENARIOS
    //To get ProductDetails By MatchType MatchStatus Active And ItemNumber.
    public static RestResponse getProductDetailsByMatchTypeMatchStatusActiveAndItemNumber() {
        return new RestResponse(
                sendRequest("itemnumberwithmatchtypematchstatusactive", "matchtypematchstatusactive", false));
    }

   //To get ProductDetails By MatchType MatchStatus Approved And ItemNumber.
    public static RestResponse getProductDetailsByMatchTypeMatchStatusApprovedAndItemNumber() {
        return new RestResponse(
                sendRequest("itemnumberwithmatchtypematchstatusapproved", "matchtypematchstatusapproved", false));
    }

   //To get ProductDetails By Valid MatchType Valid ItemNumber MatchedSupplierPartNumber Equals ManufacturerNumber In ProductMaster.
    public static RestResponse getProductDetailsByValidMatchTypeValidItemNumberMatchedSupplierPartNumberEqualsManufacturerNumberInProductMaster() {
        return new RestResponse(sendRequest(
                "ValidItemNumberMatchedSupplierPartNumberEqualsManufacturerNumberInProductMaster", "matchtype", false));
    }
    
   //To get ProductDetails By Valid MatchType Valid ItemNumber or ManufacturerNumber In ProductMaster.
    public static RestResponse getProductDetailsByValidMatchTypeValidItemNumberorManufacturerNumberInProductMaster() {
        return new RestResponse(sendRequest(
                "ItemNumberorManufacturerNumberInProductMaster", "matchtype", false));
    }
    // NEGATIVE SCENARIOS
    //To get ProductDetails By MatchType MatchStatus Other Than Active Approved And ItemNumber.
    public static RestResponse getProductDetailsByMatchTypeMatchStatusOtherThanActiveApprovedAndItemNumber() {
        return new RestResponse(sendRequest("itemnumber", "matchtypematchstatusotherthanactiveapproved", false));
    }

   //To get ProductDetails By Valid MatchType Valid ItemNumber MatchedSupplierPartNumber Not In ProductMaster.
    public static RestResponse getProductDetailsByValidMatchTypeValidItemNumberMatchedSupplierPartNumberNotInProductMaster() {
        return new RestResponse(
                sendRequest("ItemOrManufacturerNumberExistInProductMatchButNotInProductMasterNMatchedSupplierPartNumberNotExistInProductMaster", "matchtype", false));
    }

   //To get ProductDetails By ItemNumber Exist In ProductMaster ButNot In ProductMatch.
    public static RestResponse getProductDetailsByItemNumberExistInProductMasterButNotInProductMatch() {
        return new RestResponse(sendRequest("ItemNumberExistInProductMasterButNotProductMatch", "matchtype", false));
    }
    
   //To get ProductDetails By ValidMatchType And ItemNumbe rNot Exist In ProductMaster.
    public static RestResponse getProductDetailsByValidMatchTypeAndItemNumberNotExistInProductMaster() {
        return new RestResponse(sendRequest("itemnumbernotexistinproductmaster", "matchtype", false));
    }

  //To get ProductDetails By InvalidMatchType And ValidItemNumber.
    public static RestResponse getProductDetailsByInvalidMatchTypeAndValidItemNumber() {
        return new RestResponse(sendRequest("itemnumber", "invalidmatchtype", false));
    }

  //To get ProductDetails By InvalidMatchType And ItemNumber Not Exist InProductMaster.
    public static RestResponse getProductDetailsByInvalidMatchTypeAndItemNumberNotExistInProductMaster() {
        return new RestResponse(sendRequest("itemnumbernotexistinproductmaster", "invalidmatchtype", false));
    }

   // Missing Mandatory Fields
    public static RestResponse getProductDetailsByMissingMandatoryData() {

        String contextPath = "?matchType=" + ConfigFileReader.getProperty("matchtype")
                + "&itemNumber=" + ConfigFileReader.getProperty("itemnumber")
                + "&pageNumber=" + ConfigFileReader.getProperty("pageNumber")
                + "&pageSize=" + ConfigFileReader.getProperty("pageSize");

        RequestSpecification request = RestAssured.given().baseUri(BASE_URI);

        request.header("Content-Type", Constants.CONTENT_TYPE)
                .header("X-Correlation-Id", Constants.X_Correlation_Id1)
                .header("Application-Name", Constants.Application_Name)
                .header("Authorization", "Bearer " + token);

        Response response = request.get(DSRoute.getProductDetailsByItemnumberandMatchtypeRoute() + contextPath);
        return new RestResponse(response);
    }

    // EMPTY FIELD SCENARIOS
    public static RestResponse getProductDetailsByEmptyItemNumber() {
        return new RestResponse(sendRequest("emptyitemnumber", "matchtype", true));
    }

    public static RestResponse getProductDetailsByEmptyMatchType() {
        return new RestResponse(sendRequest("itemnumber", "emptymatchtype", true));
    }

    public static RestResponse getProductDetailsByEmptyItemNumberAndEmptyMatchType() {
        return new RestResponse(sendRequest("emptyitemnumber", "emptymatchtype", true));
    }

    
   // Extract Product Details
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

    //  Extract Duplicate Products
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
