package com.ds.stepdefs.suppliers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.Assert;

import com.ds.Endpoints.GetProductPricesWithProductnoPricetypeEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetProductPricesWithProductnoPricetypeSteps {

    public static Scenario scenario;
    private static RestResponse response;
    
    Set<String> expectedKeys = new HashSet<>(Arrays.asList(
    	    "supplier", "itemNumber", "manufacturerName", "manufacturerNumber",
    	    "mainCategory", "subCategory", "brand", "productName", "description",
    	    "priceEffectiveDate", "productSource", "price", "priceType",
    	    "pricingSource", "uom", "qtyPerUom", "orderQtyNotes", "matchField"
    	));
    List<Map<String, String>> actualValues = new ArrayList<>();

    @Before
    public void beforeScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    // 200 success scenario with itemno and pricetype
    @When("Get the product prices with itemno and pricetype")
    public void get_the_product_prices_with_itemno_and_pricetype() {
        response = GetProductPricesWithProductnoPricetypeEndpoint.getProductPricesByItemnumberAndPriceType();
        System.out.println(response);
    }

    @Then("list of all product prices with itemno are received")
    public void list_of_all_product_prices_with_itemno_are_received() {
        scenario.log("Response status code: " + response.getStatusCode());
        scenario.log("Product prices list: " + response.getContent());

        actualValues = GetProductPricesWithProductnoPricetypeEndpoint.getProductPriceList(response); // returns List<Map<String, String>>

        for (Map<String, String> productEntry : actualValues) {
            Set<String> actualKeys = productEntry.keySet();
            Assert.assertEquals("Mismatch in attribute keys", expectedKeys, actualKeys);
        }
        System.out.println("Actual values: " + actualValues);
    }

    // 200 success scenario with manufacturerno and pricetype
    @When("Get the product prices with manufacturerno and pricetype")
    public void get_the_product_prices_with_manufacturerno_and_pricetype() {
        response = GetProductPricesWithProductnoPricetypeEndpoint.getProductPricesByManufacturernumberAndPriceType();
        System.out.println(response);
    }

    @Then("list of all product prices with manufacturerno are received")
    public void list_of_all_product_prices_with_manufacturerno_are_received() {
        scenario.log("Response status code: " + response.getStatusCode());
        scenario.log("Product prices list: " + response.getContent());
        actualValues = GetProductPricesWithProductnoPricetypeEndpoint.getProductPriceList(response);
        for (Map<String, String> productEntry : actualValues) {
            Set<String> actualKeys = productEntry.keySet();
            Assert.assertEquals("Mismatch in attribute keys", expectedKeys, actualKeys);
        }
        System.out.println("Actual values: " + actualValues);
   
    }

    // 404 not found with invalid itemno and valid pricetype
    @When("Get the product prices with invalid itemno and valid pricetype")
    public void get_the_product_prices_with_invalid_itemno_and_valid_pricetype() {
        response = GetProductPricesWithProductnoPricetypeEndpoint.getProductPricesByInvalidItemnumberAndValidPriceType();
        System.out.println(response);
    }

    @Then("list of all product prices with invalid itemno and valid pricetype are received")
    public void list_of_all_product_prices_with_invalid_itemno_and_valid_pricetype_are_received() {
        scenario.log("Response status code: " + response.getStatusCode());
        scenario.log("Response content: " + response.getContent());
        Assert.assertEquals("Expected 404 not found", 404, response.getStatusCode());
    }

    // 404 not found with invalid manufacturerno and valid pricetype
    @When("Get the product prices with invalid manufacturerno and valid pricetype")
    public void get_the_product_prices_with_invalid_manufacturerno_and_valid_pricetype() {
        response = GetProductPricesWithProductnoPricetypeEndpoint.getProductPricesByInvalidManufacturernumberAndValidPriceType();
        System.out.println(response);
    }

    @Then("list of all product prices with invalid manufacturerno and valid pricetype are received")
    public void list_of_all_product_prices_with_invalid_manufacturerno_and_valid_pricetype_are_received() {
        scenario.log("Response status code: " + response.getStatusCode());
        scenario.log("Response content: " + response.getContent());
        Assert.assertEquals("Expected 404 not found", 404, response.getStatusCode());
    }

    // 200  with valid itemno and invalid pricetype
    @When("Get the product prices with valid itemno and invalid pricetype")
    public void get_the_product_prices_with_valid_itemno_and_invalid_pricetype() {
        response = GetProductPricesWithProductnoPricetypeEndpoint.getProductPricesByValidItemnumberAndInvalidPriceType();
        System.out.println(response);
    }

    @Then("list of all product prices with valid itemno and invalid pricetype are received")
    public void list_of_all_product_prices_with_valid_itemno_and_invalid_pricetype_are_received() {
        scenario.log("Response status code: " + response.getStatusCode());
        scenario.log("Response content: " + response.getContent());
        Assert.assertEquals("Expected 200 not found", 200, response.getStatusCode());
    }

    // 200  with valid manufacturerno and invalid pricetype
    @When("Get the product prices with valid manufacturerno and invalid pricetype")
    public void get_the_product_prices_with_valid_manufacturerno_and_invalid_pricetype() {
        response = GetProductPricesWithProductnoPricetypeEndpoint.getProductPricesByValidManufacturernumberAndInvalidPriceType();
        System.out.println(response);
    }

    @Then("list of all product prices with valid manufacturerno and invalid pricetype are received")
    public void list_of_all_product_prices_with_valid_manufacturerno_and_invalid_pricetype_are_received() {
        scenario.log("Response status code: " + response.getStatusCode());
        scenario.log("Response content: " + response.getContent());
        Assert.assertEquals("Expected 200 not found", 200, response.getStatusCode());
    }

    // 404 not found with invalid productno and invalid pricetype
    @When("Get the product prices with invalid productno and invalid pricetype")
    public void get_the_product_prices_with_invalid_productno_and_invalid_pricetype() {
        response = GetProductPricesWithProductnoPricetypeEndpoint.getProductPricesByInvalidProductnumberAndInvalidPriceType();
        System.out.println(response);
    }

    @Then("list of all product prices with invalid productno and invalid pricetype are received")
    public void list_of_all_product_prices_with_invalid_productno_and_invalid_pricetype_are_received() {
        scenario.log("Response status code: " + response.getStatusCode());
        scenario.log("Response content: " + response.getContent());
        Assert.assertEquals("Expected 404 not found", 404, response.getStatusCode());
    }

    // 400 bad request scenario with missing mandatory data
    @When("Get the product prices list with missing mandatory data")
    public void get_the_product_prices_list_with_missing_mandatory_data() {
        response = GetProductPricesWithProductnoPricetypeEndpoint.getProductPricesByMissingMandatoryData();
        System.out.println(response);
    }

    @Then("mandatory data missing for product prices error is received")
    public void mandatory_data_missing_for_product_prices_error_is_received() {
        scenario.log("Response status code: " + response.getStatusCode());
        scenario.log("Response content: " + response.getContent());
        Assert.assertEquals("Expected 400 not found", 400, response.getStatusCode());
    }

    // 500 server error scenario
    @When("Get the 500 serverdown error for product prices api")
    public void get_the_500_serverdown_error_for_product_prices_api() {
        // You may want to create a dedicated endpoint method to simulate 500 error
        response = GetProductPricesWithProductnoPricetypeEndpoint.getProductPricesByValidItemnumberAndInvalidPriceType();
        System.out.println(response);
        
    }

    @Then("verify 500 serverdown response for product prices api is received")
    public void verify_500_serverdown_response_for_product_prices_api_is_received() {
    	scenario.log("Response status code: " + response.getStatusCode());
        scenario.log("Response content: " + response.getContent());
        Assert.assertEquals("Expected 500 not found", 500, response.getStatusCode());
    }
}
