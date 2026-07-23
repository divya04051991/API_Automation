package com.ds.stepdefs.suppliers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Assert;

import com.ds.Endpoints.GetProductPricesWithProductnoSupplierEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetProductPricesWithProductnoSupplierPricetypeSteps {

    private Scenario scenario;
    private static RestResponse response;
    private static Status statusCode;
    private List<Map<String, String>> actualValues = new ArrayList<>();

    @Before
    public void beforeScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    // 200 success scenario with itemno, supplier and pricetype
    @When("Get the product prices with itemno supplier and pricetype")
    public void get_the_product_prices_with_itemno_supplier_and_pricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByItemnumberSupplierandPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with itemno supplier and pricetype are received")
    public void list_of_all_product_prices_with_itemno_supplier_and_pricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Product prices list: " + response.getContent());
        actualValues = GetProductPricesWithProductnoSupplierEndpoint.getProductPriceList(response);
        System.out.println("Actual values are :" + actualValues);
    }

    // 200 success scenario with manufacturerno supplier and pricetype
    @When("Get the product prices with manufacturerno supplier and pricetype")
    public void get_the_product_prices_with_manufacturerno_and_pricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByManufacturernumberSupplierandPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with manufacturerno supplier and pricetype are received")
    public void list_of_all_product_prices_with_manufacturerno_supplier_and_pricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Product prices list: " + response.getContent());
        actualValues = GetProductPricesWithProductnoSupplierEndpoint.getProductPriceList(response);
        System.out.println("Actual values are :" + actualValues);
    }

    // 404 not found with InvalidItemnumber ValidSupplier and ValidPriceType
    @When("Get the product prices with InvalidItemnumber ValidSupplier and ValidPriceType")
    public void get_the_product_prices_with_invaliditemnumber_validsupplier_and_validpricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByInvalidItemnumberValidSupplierandValidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with InvalidItemnumber ValidSupplier and ValidPriceType  are received")
    public void list_of_all_product_prices_with_invaliditemnumber_validsupplier_and_validpricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 404 not found with validitemnumber and invalidsupplier validpricetype
    @When("Get the product prices with validitemnumber and invalidsupplier validpricetype")
    public void get_the_product_prices_with_validitemnumber_and_invalidsupplier_validpricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByValidItemnumberandInvalidsupplierValidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with validitemnumber and invalidsupplier validpricetype are received")
    public void list_of_all_product_prices_with_validitemnumber_and_invalidsupplier_validpricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 200  with validitemnumber and validsupplier invalidpricetype
    @When("Get the product prices with validitemnumber and validsupplier invalidpricetype")
    public void get_the_product_prices_with_validitemnumber_and_validsupplier_invalidpricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByValidItemnumberandValidsupplierInvalidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with validitemnumber and validsupplier invalidpricetype are received")
    public void list_of_all_product_prices_with_validitemnumber_and_validsupplier_invalidpricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
        actualValues = GetProductPricesWithProductnoSupplierEndpoint.getProductPriceList(response);
        System.out.println("Actual values are :" + actualValues);
    }

    // 404 not found with Invalid Itemnumber and Invalidsupplier validPriceType
    @When("Get the product prices with Invalid Itemnumber and Invalidsupplier validPriceType")
    public void get_the_product_prices_with_invalid_itemnumber_and_invalidsupplier_validpricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByInvalidItemnumberandInvalidsuppliervalidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with invalid itemnumber_and_invalidsupplier_validpricetype are received")
    public void list_of_all_product_prices_with_invalid_itemnumber_and_invalidsupplier_validpricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 404 not found with Invalid Itemnumber and validsupplier InvalidPriceType
    @When("Get the product prices with Invalid Itemnumber and validsupplier InvalidPriceType")
    public void get_the_product_prices_with_invalid_itemnumber_and_validsupplier_invalidPriceType() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByInvalidItemnumberandValidSupplierInvalidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with Invalid Itemnumber and validsupplier InvalidPriceType are received")
    public void list_of_all_product_prices_with_invalid_itemnumber_and_validsupplier_invalidPriceType_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 404 not found with valid Itemnumber and Invalidsupplier InvalidPriceType
    @When("Get the product prices with valid Itemnumber and Invalidsupplier InvalidPriceType")
    public void get_the_product_prices_with_valid_Itemnumber_and_Invalidsupplier_InvalidPriceType() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByValidItemnumberandInvalidsupplierInvalidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with valid Itemnumber and invalidsupplier InvalidPriceType are received")
    public void list_of_all_product_prices_with_valid_Itemnumber_and_Invalidsupplier_InvalidPriceType_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 404 not found with Invalid Itemnumber and invalidsupplier InvalidPriceType
    @When("Get the product prices with Invalid Itemnumber and invalidsupplier InvalidPriceType")
    public void get_the_product_prices_with_invalid_itemnumber_and_invalidsupplier_invalidpricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByInvalidItemnumberandInvalidsupplierInvalidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with Invalid Itemnumber and invalidsupplier InvalidPriceType are received")
    public void list_of_all_product_prices_with_invalid_itemnumber_and_invalidsupplier_invalidpricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 404 not found with Invalid Manufacturernumber ValidSupplier and ValidPriceType
    @When("Get the product prices with Invalid Manufacturernumber ValidSupplier and ValidPriceType")
    public void get_the_product_prices_with_invalid_manufacturernumber_validsupplier_and_validpricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByInvalidManufacturernumberValidSupplierandValidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with Invalid Manufacturernumber ValidSupplier and ValidPriceType are received")
    public void list_of_all_product_prices_with_invalid_manufacturernumber_validsupplier_and_validpricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 404 not found with valid manufacturernumber and invalid supplier validpricetype
    @When("Get the product prices with valid manufacturernumber and invalid supplier validpricetype")
    public void get_the_product_prices_with_valid_manufacturernumber_and_invalid_supplier_validpricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByValidmanufacturernumberandInvalidsupplierValidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with valid manufacturernumber and invalid supplier validpricetype are received")
    public void list_of_all_product_prices_with_valid_manufacturernumber_and_invalid_supplier_validpricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 200  with validmanufacturernumber and validsupplier invalidpricetype
    @When("Get the product prices with validmanufacturernumber and validsupplier invalidpricetype")
    public void get_the_product_prices_with_validmanufacturernumber_and_validsupplier_invalidpricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByValidmanufacturernumberandValidsupplierInvalidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with valid Manufacturernumber validSupplier and invalidPriceType are received")
    public void list_of_all_product_prices_with_validmanufacturernumber_and_validsupplier_invalidpricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
        actualValues = GetProductPricesWithProductnoSupplierEndpoint.getProductPriceList(response);
        System.out.println("Actual values are :" + actualValues);
    }

    // 404 not found with Invalid manufacturernumber and Invalidsupplier validPriceType
    @When("Get the product prices with Invalid manufacturernumber and Invalidsupplier validPriceType")
    public void get_the_product_prices_with_invalidmanufacturernumber_and_invalidsupplier_validpricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByInvalidmanufacturernumberandInvalidsuppliervalidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list_of_all_product_prices_with_Invalid_Manufacturernumber_invalidSupplier_and_ValidPriceType_are_received")
    public void list_of_all_product_prices_with_invalidmanufacturernumber_and_invalidsupplier_validpricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 404 not found with valid manufacturernumber and Invalidsupplier InvalidPriceType
    @When("Get the product prices with valid manufacturernumber and Invalidsupplier InvalidPriceType")
    public void get_the_product_prices_valid_manufacturernumber_and_Invalidsupplier_InvalidPriceType() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByvalidmanufacturernumberandInvalidsupplierInvalidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list of all product prices with valid manufacturernumber and Invalidsupplier InvalidPriceType are received")
    public void list_of_all_product_prices_with_valid_manufacturernumber_and_invalidsupplier_invalidPriceType_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 404 not found with Invalid manufacturernumber and Invalidsupplier InvalidPriceType
    @When("Get the product prices with Invalid manufacturernumber and Invalidsupplier InvalidPriceType")
    public void get_the_product_prices_with_invalid_manufacturernumber_and_invalidsupplier_invalidpricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByInvalidmanufacturernumberandInvalidsupplierInvalidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list_of_all_product_prices_with_Invalid_manufacturernumber_and_Invalidsupplier_InvalidPriceType_are_received")
    public void list_of_all_product_prices_with_invalid_manufacturernumber_and_invalidsupplier_invalidpricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 404 not found with Invalid manufacturernumber and validsupplier InvalidPriceType
    @When("Get the product prices with Invalid manufacturernumber and validsupplier InvalidPriceType")
    public void get_the_product_prices_with_invalid_manufacturernumber_and_validsupplier_invalidpricetype() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByInvalidmanufacturernumberandValidSupplierInvalidPriceType();
        scenario.log("Response: " + response);
    }

    @Then("list_of_all_product_prices_with_Invalid_Manufacturernumber_and_validsupplier_InvalidPriceType_are_received")
    public void list_of_all_product_prices_with_invalid_manufacturernumber_and_validsupplier_invalidpricetype_are_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // 400 bad request scenario
    @When("Get the product prices with supplier productno list with missing mandatory data")
    public void get_the_product_prices_with_supplier_productno_list_with_missing_mandatory_data() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPrsuppliericesbymissingmandatorydata();
        scenario.log("Response: " + response);
    }

    @Then("mandatory data missing for product prices supplier productno error is received")
    public void mandatory_data_missing_for_product_prices_supplier_productno_error_is_received() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Content: " + response.getContent());
    }

    // To test 500 server error for product prices with productno supplier api
    @When("Get the 500 serverdown error for product prices with productno supplier api")
    public void get_the_500_serverdown_error_for_product_prices_with_productno_supplier_api() throws InterruptedException {
        response = GetProductPricesWithProductnoSupplierEndpoint.getProductPricesByItemnumberSupplierandPriceType();
        // Explicitly throwing an exception to simulate 500 error scenario
        throw new RuntimeException("Throwing exception explicitly!");
    }

    @Then("verify 500 serverdown response for product prices with productno supplier api is received")
    public void verify_500_serverdown_response_for_product_prices_with_productno_supplier_api_is_received() {
        int statusCode = response.getStatusCode();
        Assert.assertEquals(500, statusCode);
    }
}
