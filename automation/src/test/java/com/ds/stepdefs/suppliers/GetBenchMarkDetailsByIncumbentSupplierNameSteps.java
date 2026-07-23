package com.ds.stepdefs.suppliers;

import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Assert;

import com.ds.Endpoints.GetBenchMarkDetailsByIncumbentSupplierNameEndpoint;
import com.ds.Endpoints.GetBenchMarkdetailsByBenchMarkIdEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetBenchMarkDetailsByIncumbentSupplierNameSteps {
	public static Scenario scenario;
    private static RestResponse response;
    private static Status statusCode;
    private List<String> expectedKeys = Arrays.asList("benchmarkId","paProductDescription","paSupplierName");
    private HashMap<String, HashMap<String, String>> actualValues = new HashMap<>();
    private int expectedTotalElements = 955;
    @Before
    public void beforeScenario(Scenario scenario) {
        GetBenchMarkDetailsByIncumbentSupplierNameSteps.scenario = scenario;
    }
//200 success scenario
    @When("Get BenchMarkDetails By IncumbentSupplierName")
    public void getTheBenchMarkDetailsByIncumbentSupplierName() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameEndpoint.getBenchMarkDetailsByValidIncumbentSupplierName();
    }

    @Then("list of all BenchMarkDetails By IncumbentSupplierName are received")
    public void listOfBenchMarkDetailsByIncumbentSupplierNameAreReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());

        actualValues = GetBenchMarkDetailsByIncumbentSupplierNameEndpoint.getBenchMarkDetailsListValues(response);
        for (Map.Entry<String, HashMap<String, String>> entry : actualValues.entrySet()) {
            String IncumbentSupplierName = entry.getKey();
            HashMap<String, String> benchmarkData = entry.getValue();

            for (String expectedKey : expectedKeys) {
                assertTrue(
                    "Benchmarkdetails with IncumbentSupplierName " + IncumbentSupplierName + " is missing expected key: " + expectedKey,
                    benchmarkData.containsKey(expectedKey)
                );
            }
        }

        scenario.log("All Benchmarkdetails contain the expected keys: " + expectedKeys);
    }

        
    

    // 404 - not found
    @When("Get the Benchmark Details list with invalid IncumbentSupplierName")
    public void getBenchmarkDetailsWithInvalidIncumbentSupplierName() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameEndpoint.getBenchMarkDetailsByInValidIncumbentSupplierName();
    }

    @Then("Benchmark Details with IncumbentSupplierName not found error is received")
    public void BenchmarkDetailsWithwithIncumbentSupplierNameNotFoundErrorIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 404 Not Found", 404, response.getStatusCode());
    }

 // 400 - incumbentsuppliername cannot be empty
    @When("Get the Benchmark Details list with empty IncumbentSupplierName")
    public void getBenchmarkDetailsWithEmptyIncumbentSupplierName() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameEndpoint.getBenchMarkDetailsByEmptyIncumbentSupplierName();
    }

    @Then("IncumbentSupplierName cannot be empty error is received")
    public void IncumbentSupplierNameCannotBeEmptyErrorIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 400 Not Found", 400, response.getStatusCode());
    }
    // 400 - missing mandatory field
    @When("Get Benchmark Details list By IncumbentSupplierName with missing mandatory xcorrelation id")
    public void getBenchmarkDetailsByIncumbentSupplierNameWithMissingMandatoryData() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameEndpoint.getBenchMarkDetailsByMissingMandatoryData();
    }

    @Then("Bad request error for BenchMarkDetails By IncumbentSupplierName is received")
    public void badRequestErrorForBenchMarkDetailsByIncumbentSupplierNameIsReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 400 Bad Request", 400, response.getStatusCode());
    }

    // Duplicate check
    @When("Get the duplicate BenchmarkDetails by IncumbentSupplierName list")
    public void getDuplicateBenchmarkDetailsByIncumbentSupplierName() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameEndpoint.getBenchMarkDetailsByValidIncumbentSupplierName();
    }

    @Then("list of duplicate Benchmark Details by IncumbentSupplierName received")
    public void listOfDuplicateBenchmarkDetailsbyIncumbentSupplierNameReceived() {
        actualValues = GetBenchMarkDetailsByIncumbentSupplierNameEndpoint.getDuplicateBenchmarkDetailsListValues(response);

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
    @When("Get the 500 server error from Benchmark Details by IncumbentSupplierName api")
    public void getServerErrorFromGetBenchMarkDetailsByIncumbentSupplierNameApi() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameEndpoint.getBenchMarkDetailsByValidIncumbentSupplierName(); // Assumed to trigger 500
    }

    @Then("server error from BenchmarkDetails by IncumbentSupplierName api received")
    public void serverErrorFromBenchmarkDetailsByIncumbentSupplierNameApiReceived() {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log("Response Body: " + response.getContent());
        Assert.assertEquals("Expected 500 Internal Server Error", 500, response.getStatusCode());
    }

}
