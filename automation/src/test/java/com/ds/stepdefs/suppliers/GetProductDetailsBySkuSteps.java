package com.ds.stepdefs.suppliers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.HashMap;
import java.util.Set;

import com.ds.Endpoints.GetProductDetailsBySkuEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetProductDetailsBySkuSteps {

    public static Scenario scenario;
    private static RestResponse response;
    private HashMap<String, HashMap<String, String>> actualProducts = new HashMap<>();

    // Mandatory keys to assert
    private final Set<String> mandatoryKeys = Set.of(
            "itemNumber", "productSource", "subCategory", "manufacturerName", "description",
            "upc", "unspsc", "productName", "manufacturerNumber", "supplier", "mainCategory",
            "brand", "matchField", "effectiveDate"
    );

    @Before
    public void beforeScenario(Scenario scenario) {
        GetProductDetailsBySkuSteps.scenario = scenario;
    }

    private void assertMandatoryKeys(HashMap<String, String> product) {
        for (String key : mandatoryKeys) {
            assertTrue("Missing mandatory key: " + key, product.containsKey(key));
        }
    }

    // ------------------------------ VALID SCENARIOS ------------------------------

    @When("product number equals item number and exists in product master and product match")
    public void get_productDetails_item_exists_master_match() {
        response = GetProductDetailsBySkuEndpoint.getProductDetailsByProductNumberEqualToItemNumberExistInProductMasterProductMatch();
    }

    @Then("validate product details for item number exist in master and match")
    public void validate_productDetails_item_exists_master_match() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySkuEndpoint.getProductDetailsListValues(response);
        if (actualProducts.isEmpty()) fail("No products found in the response.");
        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
        scenario.log("First product details: " + firstProduct);
    }

    @When("product number equals manufacturer number and exists in product master and product match")
    public void get_productDetails_manu_exists_master_match() {
        response = GetProductDetailsBySkuEndpoint.getProductDetailsByProductNumberEqualToManufacturerNumberExistInProductMasterProductMatch();
    }

    @Then("validate product details for manufacturer number exist in master and match")
    public void validate_productDetails_manu_exists_master_match() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySkuEndpoint.getProductDetailsListValues(response);
        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
    }

    @When("product number equals item number and exists in product master but not in product match")
    public void get_productDetails_item_exists_master_not_match() {
        response = GetProductDetailsBySkuEndpoint.getProductDetailsByProductNumberEqualToItemNumberExistInProductMasterButNotProductMatch();
    }

    @Then("validate product details when item number exists in master but not match")
    public void validate_productDetails_item_exists_master_not_match() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySkuEndpoint.getProductDetailsListValues(response);
        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
    }

    @When("product number equals manufacturer number and exists in product master but not in product match")
    public void get_productDetails_manu_exists_master_not_match() {
        response = GetProductDetailsBySkuEndpoint.getProductDetailsByProductNumberEqualToManufacturerNumberExistInProductMasterButNotProductMatch();
    }

    @Then("validate product details when manufacturer number exists in master but not match")
    public void validate_productDetails_manu_exists_master_not_match() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySkuEndpoint.getProductDetailsListValues(response);
        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
    }

    @When("product number equals item number and exists in product match but not in product master")
    public void get_productDetails_item_exists_match_not_master() {
        response = GetProductDetailsBySkuEndpoint.getProductDetailsByProductNumberEqualToItemNumberExistInProductMatchButNotProductMaster();
    }

    @Then("validate product details when item number exists in match but not master")
    public void validate_productDetails_item_exists_match_not_master() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySkuEndpoint.getProductDetailsListValues(response);
        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
    }

    @When("product number equals manufacturer number and exists in product match but not in product master")
    public void get_productDetails_manu_exists_match_not_master() {
        response = GetProductDetailsBySkuEndpoint.getProductDetailsByProductNumberEqualToManufacturerNumberExistInProductMatchButNotProductMaster();
    }

    @Then("validate product details when manufacturer number exists in match but not master")
    public void validate_productDetails_manu_exists_match_not_master() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySkuEndpoint.getProductDetailsListValues(response);
        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
    }

    // ------------------------------ ERROR SCENARIOS ------------------------------

    @When("product number or manufacturer number does not exist in product master or product match")
    public void get_invalid_product_number() {
        response = GetProductDetailsBySkuEndpoint.getProductDetailsByItemOrManufacturerNumberNotExistInProductMasterProductMatch();
    }

    @Then("invalid product number or manufacturer number error is received")
    public void verify_invalid_product_number() {
        scenario.log("Status: " + response.getStatusCode());
        assertEquals(404, response.getStatusCode());
    }

    @When("matched supplier part number is not found in product master although itemnumber exists in product match")
    public void get_invalid_matched_supplier_number() {
        response = GetProductDetailsBySkuEndpoint.getProductDetailsByItemOrManufacturerNumberExistInProductMatchButNotInProductMasterNMatchedSupplierPartNumberNotExistInProductMaster();
    }

    @Then("matched supplier part number not found error is received")
    public void verify_invalid_matched_supplier_number() {
        scenario.log("Status: " + response.getStatusCode());
        assertEquals(404, response.getStatusCode());
    }

    @When("product number equals matched supplier part number directly exist in product master")
    public void get_direct_equal_matched_supplier() {
        response = GetProductDetailsBySkuEndpoint.getProductDetailsByItemOrManufacturerNumberNotinMasterMatchDirectlyEqualToMatchedSupplierPartNumberNotExistInProductMaster();
    }

    @Then("product details for direct matched supplier part number error received")
    public void verify_direct_equal_matched_supplier() {
        scenario.log("Status: " + response.getStatusCode());
        assertEquals(404, response.getStatusCode());
    }

    @When("get product details with missing mandatory data for product details by sku")
    public void get_product_details_with_missing_mandatory_data_for_product_details_by_sku() {
        response = GetProductDetailsBySkuEndpoint.getProductDetailsByMissingMandatoryData();
    }

    @Then("missing mandatory for product details error by sku received")
    public void verify_missing_mandatory_data_for_product_details_error_by_sku_received() {
        scenario.log("Status: " + response.getStatusCode());
        assertEquals(400, response.getStatusCode());
    }

    @When("get product details with empty product number")
    public void get_empty_product_number() {
        response = GetProductDetailsBySkuEndpoint.getProductDetailsByEmptyProductNumber();
    }

    @Then("product number cannot be empty error is received")
    public void verify_empty_product_number() {
        scenario.log("Status: " + response.getStatusCode());
        assertEquals(400, response.getStatusCode());
    }
}
