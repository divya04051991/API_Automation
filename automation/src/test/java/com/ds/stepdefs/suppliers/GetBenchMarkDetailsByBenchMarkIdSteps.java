package com.ds.stepdefs.suppliers;

import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Assert;

import com.ds.Endpoints.GetAllSuppliersEndpoint;
import com.ds.Endpoints.GetBenchMarkdetailsByBenchMarkIdEndpoint;
import com.ds.Endpoints.GetSupplierByNameEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetBenchMarkDetailsByBenchMarkIdSteps {
	public static Scenario scenario;
    private static RestResponse response;
    private static Status statusCode;
    private List<String> expectedKeys = Arrays.asList("benchmarkId","paProductDescription","paSupplierName");
    private HashMap<String, HashMap<String, String>> actualValues = new HashMap<>();
    private int expectedTotalElements = 955;
    @Before
    public void beforeScenario(Scenario scenario) {
        GetBenchMarkDetailsByBenchMarkIdSteps.scenario = scenario;
    }
//200 success scenario
    @When("Get BenchMarkDetails By BenchmarkId")
    public void getTheBenchMarkDetailsByBenchMarkId() {
        response = GetBenchMarkdetailsByBenchMarkIdEndpoint.getBenchMarkDetailsByValidBenchMarkId();
    }

    @Then("list of all BenchMarkDetails By BenchmarkId are received")
    public void listOfBenchMarkDetailsByBenchmarkIdAreReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());

        actualValues = GetBenchMarkdetailsByBenchMarkIdEndpoint.getBenchMarkDetailsListValues(response);
        for (Map.Entry<String, HashMap<String, String>> entry : actualValues.entrySet()) {
            String benchmarkId = entry.getKey();
            HashMap<String, String> benchmarkData = entry.getValue();

            for (String expectedKey : expectedKeys) {
                assertTrue(
                    "Benchmarkdetails with ID " + benchmarkId + " is missing expected key: " + expectedKey,
                    benchmarkData.containsKey(expectedKey)
                );
            }
        }

        scenario.log("All Benchmarkdetails contain the expected keys: " + expectedKeys);
    }

        
    

    // 404 - benchmarkdetails not found with empty benchmarkid
    @When("Get the Benchmark Details list with empty Benchmarkid")
    public void getBenchmarkDetailsWithEmptyBenchmarkid() {
        response = GetBenchMarkdetailsByBenchMarkIdEndpoint.getBenchMarkDetailsByInValidBenchMarkId();
    }

    @Then("BenchmarkId cannot be empty error is received")
    public void BenchmarkIdCannotBeEmptyErrorIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 404 Not Found", 404, response.getStatusCode());
    }

 // 404 - Benchmark Details not found
    @When("Get the Benchmark Details list with invalid Benchmarkid")
    public void getBenchmarkDetailsListWithInvalidBenchmarkid() {
        response = GetBenchMarkdetailsByBenchMarkIdEndpoint.getBenchMarkDetailsByInValidBenchMarkId();
    }

    @Then("Benchmark Details not found error is received")
    public void BenchmarkDetailsNotFoundErrorIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 404 Not Found", 404, response.getStatusCode());
    }
    
    // 400 - missing mandatory field
    @When("Get Benchmark Details list with missing mandatory xcorrelation id")
    public void getBenchmarkDetailsWithMissingMandatoryData() {
        response = GetBenchMarkdetailsByBenchMarkIdEndpoint.getBenchMarkDetailsByMissingMandatoryData();
    }

    @Then("Bad request error for Benchmarkid is received")
    public void badRequestErrorForBenchmarkidIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 400 Bad Request", 400, response.getStatusCode());
    }

 // 400 - missing mandatory field
    @When("Get Benchmark Details list with empty benchmark id")
    public void getBenchmarkDetailsListWithEmptyBenchmarkId() {
        response = GetBenchMarkdetailsByBenchMarkIdEndpoint.getBenchMarkDetailsByMissingMandatoryData();
    }

    @Then(" Benchmarkid cannot be empty error is received")
    public void BenchmarkidCannotBeEmptyErrorIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 400 Bad Request", 400, response.getStatusCode());
    }
    // Duplicate check
    @When("Get the duplicate BenchmarkDetails by Benchmarkid list")
    public void getDuplicateBenchmarkDetailsByBenchmarkid() {
        response = GetBenchMarkdetailsByBenchMarkIdEndpoint.getBenchMarkDetailsByValidBenchMarkId();
    }

    @Then("list of duplicate Benchmark Details by BenchmarkId received")
    public void listOfDuplicateBenchmarkDetailsbyBenchmarkIdReceived() {
        actualValues = GetBenchMarkdetailsByBenchMarkIdEndpoint.getDuplicateBenchmarkDetailsListValues(response);

        if (actualValues.isEmpty()) {
            scenario.log("✅ No duplicate Benchmark IDs found.");
        } else {
            scenario.log("❌ Duplicate Benchmark IDs detected:");
            for (Map.Entry<String, HashMap<String, String>> entry : actualValues.entrySet()) {
                scenario.log("ID: " + entry.getKey() + " => " + entry.getValue());
            }
        }

        Assert.assertTrue("Duplicate Benchmark Ids should  exist", actualValues.isEmpty());
    }

    // 500 - server error 
    @When("Get the 500 server error from Benchmark Details api")
    public void getServerErrorFromGetBenchMarkDetailsApi() {
        response = GetBenchMarkdetailsByBenchMarkIdEndpoint.getBenchMarkDetailsByInValidBenchMarkId(); // Assumed to trigger 500
    }

    @Then("server error from BenchmarkDetails api received")
    public void serverErrorFromBenchmarkDetailsApiReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 500 Internal Server Error", 500, response.getStatusCode());
    }

    
}
