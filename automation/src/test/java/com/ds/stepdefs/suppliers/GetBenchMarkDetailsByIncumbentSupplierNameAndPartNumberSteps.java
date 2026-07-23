package com.ds.stepdefs.suppliers;


	

	import java.util.HashMap;
import java.util.HashSet;
	import java.util.Set;

	import org.junit.Assert;

	import com.ds.Endpoints.GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint;
import com.ds.Endpoints.GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint;
import com.ds.Endpoints.GetProductSpecificationsBySupplierItemnumberEndpoint;
	import com.ds.apiEngine.RestResponse;

	import io.cucumber.java.Before;
	import io.cucumber.java.Scenario;
	import io.cucumber.java.Status;
	import io.cucumber.java.en.Then;
	import io.cucumber.java.en.When;
	public class GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberSteps {
		private static Scenario scenario;
	    private static RestResponse response;
	    private static Status statusCode;

	    private Set<String> actualValues = new HashSet<>();
	    Set<String> expectedKeys = new HashSet<>();
	    

	    @Before
	    public void beforeScenario(Scenario scenario) {
	    	GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberSteps.scenario = scenario;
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
	    @When("Get the Benchmark Details by the IncumbentSupplierName and PartNumber")
	    public void getBenchmarkDetailsByValidIncumbentSupplierNameAndValidPartNumber() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint
	                        .getBenchMarkDetailsByIncumbentSupplierNameAndPartNumber();
	    }

	    @Then("list of all Benchmark Details by the IncumbentSupplierName and PartNumber are received")
	    public void listofallBenchmarkDetailsbytheIncumbentSupplierNameandPatNumberarereceived() {

	        logResponse("Benchmark Details received.");

	        HashMap<String, HashMap<String, String>> actualMap =
	                GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint
	                        .getBenchMarkDetailsListValues(response);

	        // Expected field names found in each benchmark record
	        Set<String> expectedKeys = Set.of(
	                "benchmarkId",
	                "paSupplierName",
	                "paProductDescription",
	                "paPackPrice",
	                "matchType",
	                "memberName",
	                "paSupplierPartNumber"
	        );

	        // Validating each record
	        for (HashMap<String, String> record : actualMap.values()) {

	            Assert.assertTrue(
	                    "One or more expected keys missing. Expected: " + expectedKeys +
	                            " but got: " + record.keySet(),
	                    record.keySet().containsAll(expectedKeys)
	            );
	        }
	    }
	    // 404 - valid incumbentsuppliername, invalid Part Number
	    @When("Get the BenchMarkDetails list with the valid IncumbentSupplierName and invalidPartNumber")
	    public void getBenchmarkDetailslistWithTheValidIncumbentSupplierNameandinvalidPartNumber() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint.getBenchMarkDetailsByValidIncumbentSupplierNameAndInvalidPartNumber();
	    }

	    @Then("PartNumber for BenchMarkDetails with IncumbentSupplierName and PartNumber Api are not found error received")
	    public void PartNumberForBenchMarkDetailsNotFoundErrorReceived() {
	        logResponse("404 - Invalid Part Number.");
	        Assert.assertEquals("Expected 404 is not recieved", 404,response.getStatusCode());
	    }

	    // 400 - missing mandatory data
	    @When("Get the BenchMarkDetails list by IncumbentSupplierName and PartNumber with missing mandatory data")
	    public void getBenchMarkDetailsByIncumbentSupplierNameAndPartNumberWithMissingMandatoryData() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint.getBenchMarkDetailsByMissingMandatoryDataWithIncumbentSupplierNameAndPartNumber();
	    }

	    @Then("mandatory data missing for BenchMarkDetails list by IncumbentSupplierName and PartNumber error is received")
	    public void MandatoryDataMissingForBenchMarkDetailsListByIncumbentSupplierNameAndPartNumberErrorisReceived() {
	        logResponse("400 - Missing mandatory data.");
	        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
	    }

	    // 404 - invalid incumbentsuppliername, valid partnumber
	    @When("Get the BenchMarkDetails list with invalid IncumbentSupplierName and valid PartNumber")
	    public void getBenchMarkDetailsListWithInvalidIncumbentSupplierNameAndValidPartNumber() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint.getBenchMarkDetailsByInvalidIncumbentSupplierNameAndValidPartNumber();
	    }

	    @Then("IncumbentSupplierName  for BenchMarkDetails with IncumbentSupplierName and PartNumber Api is not found error is received")
	    public void IncumbentSupplierNameForBenchMarkDetailsWithIncumbentSupplierNameAndPartNumberApiNotFoundErrorIsReceived() {
	        logResponse("404 - Invalid IncumbentSupplierName.");
	        Assert.assertEquals("Expected 404 is not recieved", 404,response.getStatusCode());
	    }

	    // 404 - invalid incumbent supplier name and invalid partnumber
	    @When("Get the BenchMarkDetails list with invalid incumbent supplier name and invalid partnumber")
	    public void getTheBenchMarkDetailsListWithInvalidIncumbentSupplierNameAndInvalidPartNumber() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint.getBenchMarkDetailsByInvalidIncumbentSupplierNameAndInvalidPartNumber();
	    }

	    @Then("Invalid IncumbentSupplierName and InvalidPartNumber  error is received")
	    public void InvalidIncumbentSupplierNameAndInvalidPartNumberErrorIsReceived() {
	        logResponse("404 - Invalid IncumbentSupplierName And InvalidPartNumber.");
	        Assert.assertEquals("Expected 404 is not recieved", 404,response.getStatusCode());
	    }

	  // 400 - empty incumbentsuppliername and empty partnumber
	    @When("Get the Benchmark Details by the Empty IncumbentSupplierName and PartNumber")
	    public void getBenchmarkDetailsByEmptyIncumbentSupplierNameAndPartNumber() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint.getBenchMarkDetailsByEmptyIncumbentSupplierNameAndValidPartNumber();
	    }

	    @Then("IncumbentSupplierName can not be empty for IncumbentSupplierName and PartNumber Api error is received")
	    public void IncumbentSupplierNameCanNotBeEmptyForIncumbentSupplierNameAndPartNumberApiErrorIsReceived() {
	        logResponse("400 - IncumbentSupplierName can not be empty for incumbentSupplierName and PartNumber Api error is received.");
	        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
	    }

	    // 400 - valid incumbentsuppliername, Empty Part Number
	    @When("Get the BenchMarkDetails list with the valid IncumbentSupplierName and Empty Part Number")
	    public void getBenchmarkDetailslistWithTheValidIncumbentSupplierNameandEmptyPartNumber() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint.getBenchMarkDetailsByValidIncumbentSupplierNameAndEmptyPartNumber();
	    }

	    @Then("Empty PartNumber for BenchMark Details with IncumbentSupplierName and PartNumber Api  error received")
	    public void EmptyPartNumberForBenchMarkDetailsWithIncumbentSupplierNameAndPartNumberApiErrorReceived() {
	        logResponse("400 -  Part Number cannot be empty.");
	        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
	    }

	 // 400 - Empty incumbentsuppliername, Empty partnumber
	    @When("Get the BenchMarkDetails list with the Empty IncumbentSupplierName and Empty partnumber")
	    public void getBenchmarkDetailslistWithTheEmptyIncumbentSupplierNameandEmptyPartNumber() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint.getBenchMarkDetailsByEmptyIncumbentSupplierNameAndEmptyPartNumber();
	    }

	    @Then("Empty partnumber, IncumbentSupplierName for BenchMark Details  error received")
	    public void EmptyPartNumberIncumbentSupplierNameForBenchMarkDetailsErrorReceived() {
	        logResponse("400 - IncumbentSupplierName and Part Number cannot be empty.");
	        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
	    }
	    //500 serverdown error for BenchMarkDetails by IncumbentSupplierName and Part Number API
	    @When("Get the 500 serverdown error for BenchMarkDetails by IncumbentSupplierName and PartNumber API")
	    public void GetThe500ServerdownErrorForBenchMarkDetailsByIncumbentSupplierNameAndPartNumberAPI() {
	        // 
	        response = GetBenchMarkDetailsByIncumbentSupplierNameAndPartNumberEndpoint.getBenchMarkDetailsByIncumbentSupplierNameAndPartNumber();
	    }

	    @Then("verify 500 serverdown response for BenchMarkDetails by IncumbentSupplierName and PartNumber API is received")
	    public void Verify500ServerdownResponseForBenchMarkDetailsByIncumbentSupplierNameAndPartNumberAPIIsReceived() {
	        int status = response.getStatusCode();
	        Assert.assertEquals("Expected HTTP 500 but got: " + status, 500, status);
	    }
	}


