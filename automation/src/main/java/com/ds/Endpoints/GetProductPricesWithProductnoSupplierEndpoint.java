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

public class GetProductPricesWithProductnoSupplierEndpoint {

    public static Response response;
    static String token = TokenManager.getToken("DSSI", "dssiUser", "dssi@123!");
    private static String buildQueryParams(String productNumberKey, String supplierKey, String priceTypeKey) {
        String productNumber = ConfigFileReader.getProperty(productNumberKey);
        String supplier = ConfigFileReader.getProperty(supplierKey);
        String priceType = ConfigFileReader.getProperty(priceTypeKey);
        return "?productNumber=" + productNumber + "&supplier=" + supplier + "&priceType=" + priceType;
    }

    private static Response getProductPrices(String productNumberKey, String supplierKey, String priceTypeKey) throws InterruptedException {
        String contextPath = buildQueryParams(productNumberKey, supplierKey, priceTypeKey);
        RestAssured.baseURI = Constants.DS_BASE_URI_PRICING;

        RequestSpecification request = RestAssured.given()
            .header("Content-Type", Constants.CONTENT_TYPE)
            .header("X-Correlation-Id", Constants.X_Correlation_Id)
            .header("Application-Name", Constants.Application_Name)
            .header("Authorization", "Bearer " + token);

        return request.get(DSRoute.getProductPricesBySkuSupplierRoute() + contextPath);
    }

    private static RestResponse callEndpoint(String productNumberKey, String supplierKey, String priceTypeKey) throws InterruptedException {
        return new RestResponse(getProductPrices(productNumberKey, supplierKey, priceTypeKey));
    }

    // Public methods matching stepdefs method names exactly

    public static RestResponse getProductPricesByItemnumberSupplierandPriceType() throws InterruptedException {
        return callEndpoint("itemnumber", "supplier", "priceType");
    }

    public static RestResponse getProductPricesByManufacturernumberSupplierandPriceType() throws InterruptedException {
        return callEndpoint("manufacturernumber", "supplier", "priceType");
    }

    public static RestResponse getProductPricesByInvalidItemnumberValidSupplierandValidPriceType() throws InterruptedException {
        return callEndpoint("invaliditemnumber", "supplier", "priceType");
    }

    public static RestResponse getProductPricesByValidItemnumberandInvalidsupplierValidPriceType() throws InterruptedException {
        return callEndpoint("itemnumber", "invalidsupplier", "priceType");
    }

    public static RestResponse getProductPricesByValidItemnumberandValidsupplierInvalidPriceType() throws InterruptedException {
        return callEndpoint("itemnumber", "supplier", "invalidpriceType");
    }

    public static RestResponse getProductPricesByInvalidItemnumberandInvalidsuppliervalidPriceType() throws InterruptedException {
        return callEndpoint("invaliditemnumber", "invalidsupplier", "priceType");
    }

    public static RestResponse getProductPricesByInvalidItemnumberandValidSupplierInvalidPriceType() throws InterruptedException {
        return callEndpoint("invaliditemnumber", "supplier", "invalidpriceType");
    }

    public static RestResponse getProductPricesByValidItemnumberandInvalidsupplierInvalidPriceType() throws InterruptedException {
        return callEndpoint("itemnumber", "invalidsupplier", "invalidpriceType");
    }

    public static RestResponse getProductPricesByInvalidItemnumberandInvalidsupplierInvalidPriceType() throws InterruptedException {
        return callEndpoint("invaliditemnumber", "invalidsupplier", "invalidpriceType");
    }

    public static RestResponse getProductPricesByInvalidManufacturernumberValidSupplierandValidPriceType() throws InterruptedException {
        return callEndpoint("invalidmanufacturernumber", "supplier", "priceType");
    }

    public static RestResponse getProductPricesByValidmanufacturernumberandInvalidsupplierValidPriceType() throws InterruptedException {
        return callEndpoint("manufacturernumber", "invalidsupplier", "priceType");
    }

    public static RestResponse getProductPricesByValidmanufacturernumberandValidsupplierInvalidPriceType() throws InterruptedException {
        return callEndpoint("manufacturernumber", "supplier", "invalidpriceType");
    }

    public static RestResponse getProductPricesByInvalidmanufacturernumberandInvalidsuppliervalidPriceType() throws InterruptedException {
        return callEndpoint("invalidmanufacturernumber", "invalidsupplier", "priceType");
    }

    public static RestResponse getProductPricesByInvalidmanufacturernumberandValidSupplierInvalidPriceType() throws InterruptedException {
        return callEndpoint("invalidmanufacturernumber", "supplier", "invalidpriceType");
    }

    public static RestResponse getProductPricesByvalidmanufacturernumberandInvalidsupplierInvalidPriceType() throws InterruptedException {
        return callEndpoint("manufacturernumber", "invalidsupplier", "invalidpriceType");
    }

    public static RestResponse getProductPricesByInvalidmanufacturernumberandInvalidsupplierInvalidPriceType() throws InterruptedException {
        return callEndpoint("invalidmanufacturernumber", "invalidsupplier", "invalidpriceType");
    }

    // Missing mandatory data scenario
    public static RestResponse getProductPrsuppliericesbymissingmandatorydata() throws InterruptedException {
        // Assuming some mandatory data missing, adjust as needed.
        // Example: Not sending 'priceType' parameter
        String productNumber = ConfigFileReader.getProperty("productNumber");
        String supplier = ConfigFileReader.getProperty("supplier");
        String contextPath = "?productNumber=" + productNumber + "&supplier=" + supplier; // Missing priceType param intentionally

        RestAssured.baseURI = Constants.DS_BASE_URI_PRICING;

        RequestSpecification request = RestAssured.given()
            .header("Content-Type", Constants.CONTENT_TYPE)
            .header("X-Correlation-Id", Constants.X_Correlation_Id1)
            .header("Application-Name", Constants.Application_Name)
            .header("Authorization", "Bearer " + token);

        response = request.get(DSRoute.getProductPricesBySkuSupplierRoute() + contextPath);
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
