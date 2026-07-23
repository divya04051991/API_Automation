package com.ds.stepdefs.suppliers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Assert;

import com.ds.Endpoints.GetSupplierByCategoryEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetSupplierByCategorySteps {

    public static Scenario scenario;
    private static RestResponse response;
    public static Status statusCode;
    private List<String> expectedKeys = Arrays.asList("id", "paStandardizedName", "paCategory");
    private HashMap<String, HashMap<String, String>> actualValues = new HashMap<>();
    private int expectedTotalElements = 111;
    @Before
    public void beforeScenario(Scenario scenario) {
        GetSupplierByCategorySteps.scenario = scenario;
    }

    // ✅ 200 Success Scenario
    @When("Get the suppliers by category name")
    public void getTheSuppliersByCategoryName() {
        response = GetSupplierByCategoryEndpoint.getSuppliersByValidCategory();
    }

    @Then("list of all suppliers by category name are received")
    public void listOfAllSuppliersByCategoryNameReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());

        actualValues = GetSupplierByCategoryEndpoint.getSupplierListValues(response);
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
      System.out.println("Received Supplier Data: " + actualValues);
    }
    // ✅ 404 Not Found
    @When("Get the suppliers list with invalid category name")
    public void getSuppliersWithInvalidCategoryName() {
        response = GetSupplierByCategoryEndpoint.getSuppliersByInvalidCategory();
    }

    @Then("supplier category not found error is received")
    public void supplierCategoryNotFoundErrorIsReceived() {
        scenario.log("Invalid Category Name - Status: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        assertEquals("Expected 404 Not Found status", 404, response.getStatusCode());
    }

    // ✅ 400 Bad Request (Missing Correlation ID)
    @When("Get the suppliers by category list with missing xcorrelation id")
    public void getSuppliersByCategoryMissingCorrelationId() {
        response = GetSupplierByCategoryEndpoint.getSuppliersByCategoryMissingMandatoryData();
    }

    @Then("mandatory data missing error is received")
    public void mandatoryDataMissingErrorIsReceived() {
        scenario.log("Missing Mandatory Data - Status: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        assertEquals("Expected 400 Not Found status", 400, response.getStatusCode());
    }

 // ✅ 400 Bad Request (with empty category name)
    @When("Get the suppliers by category with empty category name")
    public void getSuppliersByEmptyCategoryName() {
        response = GetSupplierByCategoryEndpoint.getSuppliersByEmptyCategoryName();
    }

    @Then("category name cannot be empty error is received")
    public void categoryNameCannotBeEmptyIsReceived() {
        scenario.log("Missing Mandatory Data - Status: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        assertEquals("Expected 400 Not Found status", 400, response.getStatusCode());
    }
    // ✅ Duplicate Supplier Check
    @When("Get the duplicate suppliers list with category name")
    public void getDuplicateSuppliersWithCategoryName() {
        response = GetSupplierByCategoryEndpoint.getSuppliersByValidCategory();
    }

    @Then("list of duplicate suppliers list with category name received")
    public void listOfDuplicateSuppliersWithCategoryNameReceived() {
        actualValues = GetSupplierByCategoryEndpoint.getDuplicateSupplierListValues(response);

        if (actualValues.isEmpty()) {
            System.out.println("✅ No duplicate supplier IDs found.");
        } else {
            System.out.println("❌ Duplicate supplier IDs detected:");
            actualValues.forEach((id, data) -> System.out.println("ID: " + id + " => " + data));
        }
    }

    // ✅ 500 Internal Server Error (Simulated)
    @When("server error with category name api")
    public void simulateServerErrorWithCategoryApi() {
        response = GetSupplierByCategoryEndpoint.getSuppliersByValidCategory();  // Simulate error on backend
    }

    @Then("server error with category name api received")
    public void serverErrorWithCategoryNameApiReceived() {
    	scenario.log("Status Code: " + response.getStatusCode());
        Assert.assertEquals("Expected 500 Internal Server Error not Found", 500, response.getStatusCode());
    }

    // ✅ Total Elements Verification
    @When("Get the total count of suppliers with category name")
    public void getTotalCountOfSuppliersByCategory() {
        response = GetSupplierByCategoryEndpoint.getSuppliersByValidCategory();
    }

    @Then("verify total count of suppliers with category name received")
    public void verifyTotalCountOfSuppliersWithCategoryName() {
        int actualTotalElements = GetSupplierByCategoryEndpoint.getTotalElements(response);
        scenario.log("Total elements received: " + actualTotalElements);
        Assert.assertEquals("Mismatch in total elements count", expectedTotalElements, actualTotalElements);
    }
}
