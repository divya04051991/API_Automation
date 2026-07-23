package com.ds.stepdefs.suppliers;

import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Assert;

import com.ds.Endpoints.GetAllSuppliersEndpoint;
import com.ds.Endpoints.GetSupplierByNameEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetSupplierByNameSteps {

    public static Scenario scenario;
    private static RestResponse response;
    private static Status statusCode;
    private List<String> expectedKeys = Arrays.asList("id", "paStandardizedName", "paCategory");
    private HashMap<String, HashMap<String, String>> actualValues = new HashMap<>();
    private int expectedTotalElements = 955;
    @Before
    public void beforeScenario(Scenario scenario) {
        GetSupplierByNameSteps.scenario = scenario;
    }
//200 success scenario
    @When("Get the suppliers by name")
    public void getTheSuppliersByName() {
        response = GetSupplierByNameEndpoint.getSuppliersByValidName();
    }

    @Then("list of all suppliers by name are received")
    public void listOfAllSuppliersByNameAreReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());

        actualValues = GetSupplierByNameEndpoint.getSupplierByNameListValues(response);
        for (Map.Entry<String, HashMap<String, String>> entry : actualValues.entrySet()) {
            String supplierId = entry.getKey();
            HashMap<String, String> supplierData = entry.getValue();

            for (String expectedKey : expectedKeys) {
                assertTrue(
                    "Supplier with ID " + supplierId + " is missing expected key: " + expectedKey,
                    supplierData.containsKey(expectedKey)
                );
            }
        }

        scenario.log("All suppliers contain the expected keys: " + expectedKeys);
    }

        
    

    // 404 - not found
    @When("Get the suppliers list with invalid name")
    public void getSuppliersWithInvalidName() {
        response = GetSupplierByNameEndpoint.getSuppliersByInvalidName();
    }

    @Then("supplier not found error is received")
    public void supplierNotFoundErrorIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 404 Not Found", 404, response.getStatusCode());
    }

    // 400 - missing mandatory field
    @When("Get the suppliers list with missing mandatory xcorrelation id")
    public void getSuppliersWithMissingMandatoryData() {
        response = GetSupplierByNameEndpoint.getSuppliersByMissingMandatoryData();
    }

    @Then("Bad request error for supplier name is received")
    public void badRequestErrorForSupplierNameIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 400 Bad Request", 400, response.getStatusCode());
    }

 // 400 - empty mandatory field
    @When("Get the suppliers list with empty supplier name")
    public void getSuppliersWithEmptySupplierName() {
        response = GetSupplierByNameEndpoint.getSuppliersByEmptySupplierName();
    }

    @Then("supplier name cannot be empty message is received")
    public void supplierNameCannotBeEmptyMessageIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 400 Bad Request", 400, response.getStatusCode());
    }
    // Duplicate check
    @When("Get the duplicate suppliers by name list")
    public void getDuplicateSuppliersByName() {
        response = GetSupplierByNameEndpoint.getSuppliersByValidName();
    }

    @Then("list of duplicate suppliers by name received")
    public void listOfDuplicateSuppliersByNameReceived() {
        actualValues = GetSupplierByNameEndpoint.getDuplicateSupplierListValues(response);

        if (actualValues.isEmpty()) {
            scenario.log("✅ No duplicate supplier IDs found.");
        } else {
            scenario.log("❌ Duplicate supplier IDs detected:");
            for (Map.Entry<String, HashMap<String, String>> entry : actualValues.entrySet()) {
                scenario.log("ID: " + entry.getKey() + " => " + entry.getValue());
            }
        }

        Assert.assertTrue("Duplicate suppliers should not exist", actualValues.isEmpty());
    }

    // 500 - server error (mocked via all-suppliers endpoint for now)
    @When("Get the 500 server error from supplier api")
    public void getServerErrorFromSupplierApi() {
        response = GetAllSuppliersEndpoint.getSuppliersList(); // Assumed to trigger 500
    }

    @Then("server error from supplier api received")
    public void serverErrorFromSupplierApiReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 500 Internal Server Error", 500, response.getStatusCode());
    }

    // Name exists in supplier_variance but not in supplier table
    @When("Get the suppliers list with name in supplier variance but not in supplier")
    public void getSuppliersWithNameInSupplierVarianceOnly() {
        response = GetSupplierByNameEndpoint.getSuppliersByValidName(); // Assuming mock returns only in variance
    }

    @Then("supplier details with supplier variance is received")
    public void supplierDetailsWithSupplierVarianceIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 200 OK", 200, response.getStatusCode());
    }

}
