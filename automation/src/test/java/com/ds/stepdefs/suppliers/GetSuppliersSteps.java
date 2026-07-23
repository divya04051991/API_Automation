package com.ds.stepdefs.suppliers;

import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Assert;

import com.ds.Endpoints.GetAllSuppliersEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetSuppliersSteps {

    public static Scenario scenario;
    private static RestResponse response;
    private static Status statusCode;
    private List<String> expectedKeys = Arrays.asList("id", "paStandardizedName", "paCategory");
    private HashMap<String, HashMap<String, String>> actualValues = new HashMap<>();

    @Before
    public void beforeScenario(Scenario scenario) {
        GetSuppliersSteps.scenario = scenario;
    }

    // 200 success
    @When("Get the suppliers list")
    public void getTheSupplierList() {
        response = GetAllSuppliersEndpoint.getSuppliersList();
        scenario.log("Response received with status code: " + response.getStatusCode());
    }

    @Then("list of all suppliers received")
    public void listOfAllSuppliersReceived() {
        scenario.log("Response Body: " + response.getContent());

        actualValues = GetAllSuppliersEndpoint.getSupplierListValues(response);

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

    // 404 Not Found
    @When("Get the suppliers list with invalid request")
    public void getSuppliersListWithInvalidRequest() {
        response = GetAllSuppliersEndpoint.getSuppliersListWithInvalidRequest();
    }

    @Then("request not found error is received")
    public void requestNotFoundErrorIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 404 not found",404, response.getStatusCode());
    }

    // 400 Bad Request
    @When("Get the suppliers list with bad request")
    public void getSuppliersListWithBadRequest() {
        response = GetAllSuppliersEndpoint.getSuppliersListWithoutCorrelationId();
    }

    @Then("Bad request error is received")
    public void badRequestErrorIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 400 Error not found",400, response.getStatusCode());
    }

    // Check for duplicate suppliers
    @When("Get the duplicate suppliers list")
    public void getDuplicateSuppliersList() {
        response = GetAllSuppliersEndpoint.getSuppliersList();
    }

    @Then("list of duplicate suppliers received")
    public void listOfDuplicateSuppliersReceived() {
        actualValues = GetAllSuppliersEndpoint.getDuplicateSupplierListValues(response);

        if (actualValues.isEmpty()) {
            scenario.log("No duplicate supplier IDs found.");
        } else {
            scenario.log("Duplicate supplier IDs found:");
            actualValues.forEach((id, data) -> scenario.log("ID: " + id + " => " + data));
        }

        // Assert no duplicates (depending on requirement)
        assertTrue("Duplicate suppliers found!", actualValues.isEmpty());
    }

	
	  // 500 Internal Server Error
	  
	  @When("Check the 500 server error response") public void
	  getSuppliersListExpecting500() { response =
	  GetAllSuppliersEndpoint.getSuppliersList(); }
	  
	  @Then("500 server error for supplier API is received") public void
	  verifyServerErrorReceived() { int status = response.getStatusCode();
	  scenario.log("Status Code: " + status); scenario.log("Response Body: " +
	  response.getContent());
	  Assert.assertEquals("Expected 500 Server Error not Found",500, status); }
	 

    // Total elements validation
    @When("Get the response for total count")
    public void getResponseForTotalCount() {
        response = GetAllSuppliersEndpoint.getSuppliersList();
    }

    @Then("verify total elements in the supplier response")
    public void verifyTotalElementsInSupplierResponse() {
        int expectedTotalElements = 957;  // <-- your expected value
        int actualTotalElements = GetAllSuppliersEndpoint.getTotalElements(response);
        
        scenario.log("Expected total elements: " + expectedTotalElements);
        scenario.log("Actual total elements found in response: " + actualTotalElements);

        Assert.assertEquals("Mismatch in total elements count", expectedTotalElements, actualTotalElements);
    }
}
