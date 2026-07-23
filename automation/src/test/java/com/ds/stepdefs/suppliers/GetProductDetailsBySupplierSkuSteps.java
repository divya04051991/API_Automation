package com.ds.stepdefs.suppliers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import com.ds.Endpoints.GetProductDetailsBySupplierSkuEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetProductDetailsBySupplierSkuSteps {

    public static Scenario scenario;
    private static RestResponse response;
    private static RestResponse response1;

    HashMap<String, HashMap<String, String>> actualProducts = new HashMap<>();

    // Mandatory keys to assert
    private final Set<String> mandatoryKeys = new HashSet<>(Arrays.asList(
            "supplier", "itemNumber", "manufacturerName", "manufacturerNumber",
            "mainCategory", "subCategory", "brand", "productName", "description",
            "effectiveDate", "productSource", "matchField", "unspsc", "upc"
    ));

    @Before
    public void beforeScenario(Scenario scenario) {
        GetProductDetailsBySupplierSkuSteps.scenario = scenario;
    }

    // ------------------------------ HELPER ------------------------------
    private void assertMandatoryKeys(HashMap<String, String> product) {
        for (String key : mandatoryKeys) {
            assertTrue("Missing mandatory key: " + key, product.containsKey(key));
        }
    }

    // ------------------------------ VALID SCENARIOS ------------------------------

    @When("product number equals item number and supplier exists in product master and product match")
    public void get_product_item_supplier_master_match() {
        response = GetProductDetailsBySupplierSkuEndpoint
                .getProductDetailsByProductNumberEqualToItemNumberAndSupplierExistInProductMasterProductMatch();
    }

    @Then("validate product details for item number and supplier exist in master and match")
    public void validate_product_item_supplier_master_match() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySupplierSkuEndpoint.getProductDetailsListValues(response);

        if (actualProducts.isEmpty())
            fail("No products found in the response.");

        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
        scenario.log("First product details: " + firstProduct);
    }

    @When("product number equals manufacturer number and supplier exists in product master and product match")
    public void get_product_manu_supplier_master_match() {
        response = GetProductDetailsBySupplierSkuEndpoint
                .getProductDetailsByProductNumberEqualToManufacturerNumberAndSupplierExistInProductMasterProductMatch();
    }

    @Then("validate product details for manufacturer number and supplier exist in master and match")
    public void validate_product_manu_supplier_master_match() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySupplierSkuEndpoint.getProductDetailsListValues(response);
        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
    }

    @When("product number equals item number and supplier exists in product master but not in product match")
    public void get_product_item_supplier_master_not_match() {
        response = GetProductDetailsBySupplierSkuEndpoint
                .getProductDetailsByProductNumberEqualToItemNumberAndSupplierExistInProductMasterButNotProductMatch();
    }

    @Then("validate product details for item number and supplier exists in master but not match")
    public void validate_product_item_supplier_master_not_match() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySupplierSkuEndpoint.getProductDetailsListValues(response);
        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
    }

    @When("product number equals manufacturer number and supplier exists in product master but not in product match")
    public void get_product_manu_supplier_master_not_match() {
        response = GetProductDetailsBySupplierSkuEndpoint
                .getProductDetailsByProductNumberEqualToManufacturerNumberAndSupplierExistInProductMasterButNotProductMatch();
    }

    @Then("validate product details for manufacturer number and supplier exists in master but not match")
    public void validate_product_manu_supplier_master_not_match() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySupplierSkuEndpoint.getProductDetailsListValues(response);
        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
    }

    @When("product number equals item number and supplier exists in product match but not in product master")
    public void get_product_item_supplier_match_not_master() {
        response = GetProductDetailsBySupplierSkuEndpoint
                .getProductDetailsByProductNumberEqualToItemNumberAndSupplierExistInProductMatchButNotProductMaster();
    }

    @Then("validate product details for item number and supplier exists in match but not master")
    public void validate_product_item_supplier_match_not_master() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySupplierSkuEndpoint.getProductDetailsListValues(response);
        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
    }

    @When("product number equals manufacturer number and supplier exists in product match but not in product master")
    public void get_product_manu_supplier_match_not_master() {
        response = GetProductDetailsBySupplierSkuEndpoint
                .getProductDetailsByProductNumberEqualToManufacturerNumberAndSupplierExistInProductMatchButNotProductMaster();
    }

    @Then("validate product details for manufacturer number and supplier exists in match but not master")
    public void validate_product_manu_supplier_match_not_master() {
        scenario.log("Status Code: " + response.getStatusCode());
        actualProducts = GetProductDetailsBySupplierSkuEndpoint.getProductDetailsListValues(response);
        HashMap<String, String> firstProduct = actualProducts.values().iterator().next();
        assertMandatoryKeys(firstProduct);
    }

    // ------------------------------ ERROR SCENARIOS ------------------------------

    @When("product number or manufacturer number and supplier do not exist")
    public void get_invalid_product_supplier() {
        response = GetProductDetailsBySupplierSkuEndpoint
                .getProductDetailsByItemOrManufacturerNumberAndSupplierNotExistInProductMasterProductMatch();
    }

    @Then("invalid product number or supplier error is received")
    public void verify_invalid_product_supplier() {
        scenario.log("Status: " + response.getStatusCode());
        assertEquals(404, response.getStatusCode());
    }

    @When("product number or manufacturer number exists in match but not in master and matched supplier part number and supplier not exist")
    public void get_invalid_matched_supplier() {
        response = GetProductDetailsBySupplierSkuEndpoint
                .getProductDetailsByItemOrManufacturerNumberAndSupplierExistInProductMatchButNotInProductMasterNMatchedSupplierPartNumberNotExistInProductMaster();
    }

    @Then("matched supplier part number and supplier not found error is received")
    public void verify_invalid_matched_supplier() {
        scenario.log("Status: " + response.getStatusCode());
        assertEquals(404, response.getStatusCode());
    }

    @When("product number or manufacturer number exists but supplier does not in product master product match")
    public void get_product_exists_not_supplier() {
        response1 = GetProductDetailsBySupplierSkuEndpoint
                .getProductDetailsByItemOrManufacturerNumberExistButNotSupplierInProductMasterProductMatch();
    }

    @Then("error is received indicating supplier does not exist")
    public void verify_product_exists_not_supplier() {
        scenario.log("Status: " + response1.getStatusCode());
        assertEquals(404, response1.getStatusCode());
    }

    // ------------------------------ MISSING / EMPTY DATA (400) ------------------------------

    @When("get product details with missing mandatory data for supplier and product number")
    public void get_missing_mandatory_data() {
        response = GetProductDetailsBySupplierSkuEndpoint.getProductDetailsByMissingMandatoryData();
    }

    @Then("missing mandatory for product details by supplier and product number error is received")
    public void verify_missing_mandatory_data_for_product_details_by_supplier_and_product_number_error_is_received() {
        scenario.log("Status: " + response.getStatusCode());
        assertEquals(400, response.getStatusCode());
    }

    @When("get product details with empty product number for product details by supplier and product number")
    public void get_product_details_with_empty_product_number_for_product_details_by_supplier_and_product_number() {
        response = GetProductDetailsBySupplierSkuEndpoint.getProductDetailsByEmptyProductNumber();
    }

    @Then("empty product number for product details by supplier and product number error is received")
    public void verify_empty_product_number_for_product_details_by_supplier_and_product_number_error_is_received() {
        scenario.log("Status: " + response.getStatusCode());
        assertEquals(400, response.getStatusCode());
    }

    @When("get product details with empty supplier for product details by supplier and product number")
    public void product_details_with_empty_supplier_for_product_details_by_supplier_and_product_number() {
        response = GetProductDetailsBySupplierSkuEndpoint.getProductDetailsByEmptySupplier();
    }

    @Then("empty supplier for product details by supplier and product number error is received")
    public void verify_empty_supplier_for_product_details_by_supplier_and_product_number() {
        scenario.log("Status: " + response.getStatusCode());
        assertEquals(400, response.getStatusCode());
    }

    @When("get product details with empty product number and supplier")
    public void get_empty_product_supplier() {
        response = GetProductDetailsBySupplierSkuEndpoint.getProductDetailsByEmptyProductNumberSupplier();
    }

    @Then("empty product number and supplier error is received")
    public void verify_empty_product_supplier() {
        scenario.log("Status: " + response.getStatusCode());
        assertEquals(400, response.getStatusCode());
    }
}
