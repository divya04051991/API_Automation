package com.ds.stepdefs.suppliers;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import org.junit.Assert;

import com.ds.Endpoints.GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint;
import com.ds.Endpoints.GetProductSpecificationsBySupplierItemnumberEndpoint;
import com.ds.apiEngine.RestResponse;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeSteps {
	private static Scenario scenario;
    private static RestResponse response;
    private static Status statusCode;

    private Set<String> actualValues = new HashSet<>();
    Set<String> expectedKeys = new HashSet<>();
    

    @Before
    public void beforeScenario(Scenario scenario) {
    	GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeSteps.scenario = scenario;
        expectedKeys.add("benchmarkId");
        expectedKeys.add("paProductDescription");
        expectedKeys.add("paSupplierName");
        
    }

    // Helper method to log response
    private void logResponse(String message) {
        scenario.log("Status Code: " + response.getStatusCode());
        scenario.log(message + " Response Body: " + response.getContent());
    }

    // 200 OK scenario
    @When("Get the Benchmark Details by the IncumbentSupplierName and MatchType")
    public void getBenchmarkDetailsByValidIncumbentSupplierNameAndValidMatchType() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint.getBenchMarkDetailsByIncumbentSupplierNameAndMatchType();
    }

    @Then("list of all Benchmark Details by the IncumbentSupplierName and MatchType are received")
    public void listofallBenchmarkDetailsbytheIncumbentSupplierNameandMatchTypearereceived() {

        logResponse("Benchmark Details received.");

        // Retrieve the benchmark details map
        HashMap<String, HashMap<String, String>> benchmarkMap =
                GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint
                        .getBenchMarkDetailsListValues(response);

        // Convert inner record keys into a Set for validation
        for (HashMap<String, String> record : benchmarkMap.values()) {

            Set<String> actualKeys = record.keySet();

            Assert.assertTrue(
                    "Expected ProductSpecifications not Found. Expected: " 
                    + expectedKeys + " but found: " + actualKeys,
                    actualKeys.containsAll(expectedKeys)
            );
        }
    }

    // 404 - valid incumbentsuppliername, invalid Match Type
    @When("Get the BenchMarkDetails list with the valid IncumbentSupplierName and invalidMatchType")
    public void getBenchmarkDetailslistWithTheValidIncumbentSupplierNameandinvalidMatchType() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint.getBenchMarkDetailsByValidIncumbentSupplierNameAndInvalidMatchType();
    }

    @Then("MatchType for BenchMark Details with IncumbentSupplierName and MatchType Api are not found error received")
    public void MatchTypeForBenchMarkDetailsWithIncumbentSupplierNameAndMatchTypeApiareNotFoundErrorReceived() {
        logResponse("404 - Invalid Match Type.");
        Assert.assertEquals("Expected 404 is not recieved", 404,response.getStatusCode());
    }

    // 400 - missing mandatory data
    @When("Get the BenchMarkDetails list by IncumbentSupplierName and MatchType with missing mandatory data")
    public void getBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeWithMissingMandatoryData() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint.getBenchMarkDetailsByMissingMandatoryDataWithIncumbentSupplierNameAndMatchType();
    }

    @Then("mandatory data missing for BenchMarkDetails list by IncumbentSupplierName and MatchType error is received")
    public void MandatoryDataMissingForBenchMarkDetailsListByIncumbentSupplierNameAndMatchTypeErrorisReceived() {
        logResponse("400 - Missing mandatory data.");
        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
    }

    // 404 - invalid incumbentsuppliername, valid matchtype
    @When("Get the BenchMarkDetails list with invalid IncumbentSupplierName and valid MatchType")
    public void getBenchMarkDetailsListWithInvalidIncumbentSupplierNameAndValidMatchType() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint.getBenchMarkDetailsByInvalidIncumbentSupplierNameAndMatchType();
    }

    @Then("IncumbentSupplierName  for BenchMarkDetails with IncumbentSupplierName and MatchType Api is not found error is received")
    public void IncumbentSupplierNameForBenchMarkDetailsNotFoundErrorIsReceived() {
        logResponse("404 - Invalid IncumbentSupplierName.");
        Assert.assertEquals("Expected 404 is not recieved", 404,response.getStatusCode());
    }

    // 404 - invalid incumbent supplier name and invalid matchtype
    @When("Get the BenchMarkDetails list with invalid incumbent supplier name and invalid matchtype")
    public void getTheBenchMarkDetailsListWithInvalidIncumbentSupplierNameAndInvalidMatchtype() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint.getBenchMarkDetailsByInvalidIncumbentSupplierNameAndInvalidMatchType();
    }

    @Then("Invalid IncumbentSupplierName and InvalidMatchType  error is received")
    public void InvalidIncumbentSupplierNameAndInvalidMatchTypeErrorIsReceived() {
        logResponse("404 - Invalid IncumbentSupplierName And InvalidMatchType.");
        Assert.assertEquals("Expected 404 is not recieved", 404,response.getStatusCode());
    }

  // 400 - empty incumbentsuppliername and valid matchtype
    @When("Get the Benchmark Details by the Empty IncumbentSupplierName and  Valid MatchType")
    public void getBenchmarkDetailsByEmptyIncumbentSupplierNameAndValidMatchType() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint.getBenchMarkDetailsByEmptyIncumbentSupplierNameAndValidMatchType();
    }

    @Then("IncumbentSupplierName can not be empty for IncumbentSupplierName and MatchType Api error is received")
    public void EmptyIncumbentSupplierNameForIncumbentSupplierNameAndMatchTypeErrorIsReceived() {
        logResponse("400 - IncumbentSupplierName can not be empty error is received.");
        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
    }

    // 400 - valid incumbentsuppliername, Empty Match Type
    @When("Get the BenchMarkDetails list with the valid IncumbentSupplierName and Empty MatchType")
    public void getBenchmarkDetailslistWithTheValidIncumbentSupplierNameandEmptyMatchType() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint.getBenchMarkDetailsByValidIncumbentSupplierNameAndEmptyMatchType();
    }

    @Then("Empty MatchType for BenchMark Details with IncumbentSupplierName and MatchType Api  error received")
    public void EmptyMatchTypeForBenchMarkDetailsWithIncumbentSupplierNameAndMatchTypeApiErrorReceived() {
        logResponse("400 -  Match Type cannot be empty.");
        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
    }

 // 400 - Empty incumbentsuppliername, Empty Match Type
    @When("Get the BenchMarkDetails list with the Empty IncumbentSupplierName and Empty MatchType")
    public void getBenchmarkDetailslistWithTheEmptyIncumbentSupplierNameandEmptyMatchType() {
        response = GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint.getBenchMarkDetailsByEmptyIncumbentSupplierNameAndEmptyMatchType();
    }

    @Then("Empty MatchType, IncumbentSupplierName for BenchMark Details  error received")
    public void EmptyMatchTypeIncumbentSupplierNameForBenchMarkDetailsErrorReceived() {
        logResponse("400 - IncumbentSupplierName and Match Type cannot be empty.");
        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
    }
    //500 serverdown error for BenchMarkDetails by IncumbentSupplierName and MatchType API
    @When("Get the 500 serverdown error for BenchMarkDetails by IncumbentSupplierName and MatchType API")
    public void GetThe500ServerdownErrorForBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeAPI() {
        // 
        response = GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint.getBenchMarkDetailsByIncumbentSupplierNameAndMatchType();
    }

    @Then("verify 500 serverdown response for BenchMarkDetails by IncumbentSupplierName and MatchType API is received")
    public void Verify500ServerdownResponseForBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeAPIIsReceived() {
        int status = response.getStatusCode();
        Assert.assertEquals("Expected HTTP 500 but got: " + status, 500, status);
    }
}
