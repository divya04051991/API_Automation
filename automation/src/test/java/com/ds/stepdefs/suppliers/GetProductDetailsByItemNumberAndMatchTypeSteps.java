package com.ds.stepdefs.suppliers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import com.ds.Endpoints.GetProductDetailsByItemNumberAndMatchTypeEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetProductDetailsByItemNumberAndMatchTypeSteps {

    public static Scenario scenario;
    private static RestResponse response;

    HashMap<String, HashMap<String, String>> actualProducts = new HashMap<>();

    // Mandatory keys to assert
    private final Set<String> mandatoryKeys = new HashSet<>(Arrays.asList(
            "supplier", "itemNumber", "manufacturerName", "manufacturerNumber",
            "mainCategory", "subCategory", "brand", "productName", "description",
            "effectiveDate", "productSource", "matchField", "unspsc", "upc"
    ));

    @Before
    public void beforeScenario(Scenario scenario) {
        GetProductDetailsByItemNumberAndMatchTypeSteps.scenario = scenario;
    }

    // ------------------------------ HELPER ------------------------------
    private void assertMandatoryKeys(HashMap<String, String> product) {
        for (String key : mandatoryKeys) {
            assertTrue("Missing mandatory key: " + key, product.containsKey(key));
        }
    }

    private void validateAllProducts() {
        if (actualProducts.isEmpty()) {
            fail("No products found in the response.");
        }

        for (HashMap<String, String> product : actualProducts.values()) {
            assertMandatoryKeys(product); // Validate mandatory keys
            scenario.log("Product details: " + product);
        }
    }

    // ------------------------------ POSITIVE SCENARIOS ------------------------------

    @When("Get the product details by item number and matchtype with matchstatus active and matched supplier part no. exist in productmaster")
    public void getProductDetailsByMatchStatusActive() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByMatchTypeMatchStatusActiveAndItemNumber();
    }

    @Then("List of products with matchstatus active are received")
    public void validateMatchStatusActive() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsByItemNumberAndMatchTypeEndpoint.getProductDetailsListValues(response);
        validateAllProducts();
    }

    @When("Get the product details by item number and matchtype with matchstatus approved matched supplier part no. exist in productmaster")
    public void getProductDetailsByMatchStatusApproved() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByMatchTypeMatchStatusApprovedAndItemNumber();
    }

    @Then("List of products with matchstatus approved are received")
    public void validateMatchStatusApproved() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsByItemNumberAndMatchTypeEndpoint.getProductDetailsListValues(response);
        validateAllProducts();
    }

    @When("Get the product details by item number or manufacturer number in productmaster")
    public void getProductDetailsByItemOrManufacturerNumberInProductMaster() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByValidMatchTypeValidItemNumberorManufacturerNumberInProductMaster();
    }

    @Then("List of products by item number or manufacturer number in productmaster are received")
    public void validateProductsByItemOrManufacturerNumberInProductMaster() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsByItemNumberAndMatchTypeEndpoint.getProductDetailsListValues(response);
        validateAllProducts();
    }

    @When("Get product details with valid matchtype, valid item number, matched supplier part number equals manufacturer number in product master")
    public void getSupplierPartEqualsManufacturer() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByValidMatchTypeValidItemNumberMatchedSupplierPartNumberEqualsManufacturerNumberInProductMaster();
    }

    @Then("Products are received for supplier part equals manufacturer number")
    public void validateSupplierPartEqualsManufacturer() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsByItemNumberAndMatchTypeEndpoint.getProductDetailsListValues(response);
        validateAllProducts();
    }

    // ------------------------------ NEGATIVE SCENARIOS (404) ------------------------------

 

    @When("Get the product details by item number and matchtype with matchstatus other than active and approved")
    public void getProductDetailsByMatchStatusOtherThanActiveApproved() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByMatchTypeMatchStatusOtherThanActiveApprovedAndItemNumber();
    }

    @Then("List of products with matchstatus other than active and approved are received")
    public void validateMatchStatusOtherThanActiveApproved() {
    	scenario.log("Status Code: " + response.getStatusCode());
        assertEquals(404, response.getStatusCode());
    }

    @When("Get the product details by item number existing in product master but not in product match")
    public void getItemNumberExistInPMButNotInProductMatch() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByItemNumberExistInProductMasterButNotInProductMatch();
    }

    @Then("List of products for item number in product master but not in product match are received")
    public void validateItemNumberExistInPMButNotInProductMatch() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsByItemNumberAndMatchTypeEndpoint.getProductDetailsListValues(response);
        validateAllProducts();
    }

    
    @When("Get product details with valid matchtype, valid item number, matched supplier part number not in product master")
    public void getSupplierPartNotInPM() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByValidMatchTypeValidItemNumberMatchedSupplierPartNumberNotInProductMaster();
    }

    @Then("Products are received for supplier part not in product master")
    public void validateSupplierPartNotInPM() {
        scenario.log("Status Code: " + response.getStatusCode());
        assertEquals(404, response.getStatusCode());
    }

    @When("Get product details with valid matchtype and item number not exist in product master")
    public void getItemNumberNotExistInPM() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByValidMatchTypeAndItemNumberNotExistInProductMaster();
    }

    @Then("Item number not found error is received")
    public void validateItemNumberNotFound() {
        scenario.log("Status Code: " + response.getStatusCode());
        assertEquals(404, response.getStatusCode());
    }

    @When("Get product details with invalid matchtype and valid item number")
    public void getInvalidMatchType() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByInvalidMatchTypeAndValidItemNumber();
    }

    @Then("Matchtype not found error is received")
    public void validateInvalidMatchType() {
        scenario.log("Status Code: " + response.getStatusCode());
        assertEquals(404, response.getStatusCode());
    }

    @When("Get product details with invalid matchtype and item number not exist in product master")
    public void getInvalidMatchTypeItemNumberNotExist() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByInvalidMatchTypeAndItemNumberNotExistInProductMaster();
    }

    @Then("Matchtype and item number not found error is received")
    public void validateInvalidMatchTypeItemNumberNotExist() {
        scenario.log("Status Code: " + response.getStatusCode());
        assertEquals(404, response.getStatusCode());
    }

    // ------------------------------ BAD REQUEST SCENARIOS (400) ------------------------------

    @When("Get product details with missing mandatory data")
    public void getMissingMandatoryData() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByMissingMandatoryData();
    }

    @Then("Mandatory data missing error is received")
    public void validateMissingMandatoryData() {
        scenario.log("Status Code: " + response.getStatusCode());
        assertEquals(400, response.getStatusCode());
    }

    @When("Get product details with empty item number")
    public void getEmptyItemNumber() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByEmptyItemNumber();
    }

    @Then("Error for empty item number is received")
    public void validateEmptyItemNumber() {
        scenario.log("Status Code: " + response.getStatusCode());
        assertEquals(400, response.getStatusCode());
    }

    @When("Get product details with empty matchtype")
    public void getEmptyMatchType() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByEmptyMatchType();
    }

    @Then("Error for empty matchtype is received")
    public void validateEmptyMatchType() {
        scenario.log("Status Code: " + response.getStatusCode());
        assertEquals(400, response.getStatusCode());
    }

    @When("Get product details with empty item number and matchtype")
    public void getEmptyItemNumberMatchType() {
        response = GetProductDetailsByItemNumberAndMatchTypeEndpoint
                .getProductDetailsByEmptyItemNumberAndEmptyMatchType();
    }

    @Then("Error for empty item number and matchtype is received")
    public void validateEmptyItemNumberMatchType() {
        scenario.log("Status Code: " + response.getStatusCode());
        assertEquals(400, response.getStatusCode());
    }
}
