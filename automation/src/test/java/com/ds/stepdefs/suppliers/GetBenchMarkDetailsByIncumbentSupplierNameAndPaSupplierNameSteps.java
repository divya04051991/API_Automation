package com.ds.stepdefs.suppliers;

	import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

	import org.junit.Assert;

	import com.ds.Endpoints.GetBenchMarkDetailsByIncumbentSupplierNameAndMatchTypeEndpoint;
import com.ds.Endpoints.GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint;
import com.ds.Endpoints.GetProductSpecificationsBySupplierItemnumberEndpoint;
	import com.ds.apiEngine.RestResponse;

	import io.cucumber.java.Before;
	import io.cucumber.java.Scenario;
	import io.cucumber.java.Status;
	import io.cucumber.java.en.Then;
	import io.cucumber.java.en.When;

	public class GetBenchMarkDetailsByIncumbentSupplierNameAndPaSupplierNameSteps {
		private static Scenario scenario;
	    private static RestResponse response;
	    private static Status statusCode;

	    private Set<String> actualValues = new HashSet<>();
	    Set<String> expectedKeys = new HashSet<>();
	    

	    @Before
	    public void beforeScenario(Scenario scenario) {
	    	GetBenchMarkDetailsByIncumbentSupplierNameAndPaSupplierNameSteps.scenario = scenario;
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
	    @When("Get the Benchmark Details by the IncumbentSupplierName and PaSupplierName")
	    public void getBenchmarkDetailsByValidIncumbentSupplierNameAndValidPaSupplierName() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint.getBenchMarkDetailsByIncumbentSupplierNameAndPaSupplierName();
	    }

	    @Then("list of all Benchmark Details by the IncumbentSupplierName and PaSupplierName are received")
	    public void listofallBenchmarkDetailsbytheIncumbentSupplierNameandPaSupplierNamearereceived() {
	        logResponse("Benchmark Details received.");

	        // Step 1: Get the full result map
	        Map<String, HashMap<String, String>> benchmarkDetails =
	                GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint.getBenchMarkDetailsListValues(response);

	        // Step 2: Extract all field names from the inner maps
	        Set<String> actualKeys = new HashSet<>();
	        for (HashMap<String, String> detail : benchmarkDetails.values()) {
	            actualKeys.addAll(detail.keySet());
	        }

	        // Step 3: Assert that the expected keys are included
	        for (String expectedKey : expectedKeys) {
	            Assert.assertTrue(
	                "Expected field '" + expectedKey + "' not found in response keys: " + actualKeys,
	                actualKeys.contains(expectedKey)
	            );
	        }

	        scenario.log("All expected keys found: " + expectedKeys);
	    }


	    // 404 - valid incumbentsuppliername, invalid PaSuppliername
	    @When("Get the BenchMarkDetails list with the valid IncumbentSupplierName and invalid PaSupplierName")
	    public void getBenchmarkDetailslistWithTheValidIncumbentSupplierNameandinvalidPaSuppliername() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint.getBenchMarkDetailsByValidIncumbentSupplierNameAndInvalidPaSupplierName();
	    }

	    @Then("PaSupplierName for BenchMarkDetails with IncumbentSupplierName and PaSupplierName Api are not found error received")
	    public void PaSupplierNameForBenchMarkDetailsWithIncumbentSupplierNameAndPaSupplierNameApiAreNotFoundErrorReceived() {
	        logResponse("404 - Invalid PaSupplierName.");
	        Assert.assertEquals("Expected 404 is not recieved", 404,response.getStatusCode());
	    }

	    // 400 - missing mandatory data
	    @When("Get the BenchMarkDetails list by IncumbentSupplierName and PaSupplierName with missing mandatory data")
	    public void getBenchMarkDetailsByIncumbentSupplierNameAndPaSupplierNameWithMissingMandatoryData() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint.getBenchMarkDetailsByMissingMandatoryDataWithIncumbentSupplierNameAndPaSupplierName();
	    }

	    @Then("mandatory data missing for BenchMarkDetails list by IncumbentSupplierName and PaSupplierName error is received")
	    public void MandatoryDataMissingForBenchMarkDetailsListByIncumbentSupplierNameAndPaSupplierNameErrorisReceived() {
	        logResponse("400 - Missing mandatory data with IncumbentSupplierName and PaSupplierName.");
	        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
	    }

	    // 404 - invalid incumbentsuppliername, valid pasuppliername
	    @When("Get the BenchMarkDetails list with invalid IncumbentSupplierName and valid PaSupplierName")
	    public void getBenchMarkDetailsListWithInvalidIncumbentSupplierNameAndValidPaSupplierName() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint.getBenchMarkDetailsByInvalidIncumbentSupplierNameAndPaSupplierName();
	    }

	    @Then("IncumbentSupplierName  for BenchMarkDetails with IncumbentSupplierName and PaSupplierName Api is not found error is received")
	    public void IncumbentSupplierNameForBenchMarkDetailsWithIncumbentSupplierNameAndPaSupplierNameApiIsNotFoundErrorIsReceived() {
	        logResponse("404 - Invalid IncumbentSupplierName.");
	        Assert.assertEquals("Expected 404 is not recieved", 404,response.getStatusCode());
	    }

	    // 404 - invalid incumbent supplier name and invalid pasuppliername
	    @When("Get the BenchMarkDetails list with invalid incumbent supplier name and invalid PaSupplierName")
	    public void getTheBenchMarkDetailsListWithInvalidIncumbentSupplierNameAndInvalidPaSupplierName() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint.getBenchMarkDetailsByInvalidIncumbentSupplierNameAndInvalidPaSupplierName();
	    }

	    @Then("Invalid IncumbentSupplierName and InvalidPaSupplierName  error is received")
	    public void InvalidIncumbentSupplierNameAndInvalidPaSupplierNameErrorIsReceived() {
	        logResponse("404 - Invalid IncumbentSupplierName And InvalidPaSupplierName.");
	        Assert.assertEquals("Expected 404 is not recieved", 404,response.getStatusCode());
	    }

	  // 400 - empty incumbent supplier name and  pasuppliername
	    @When("Get the Benchmark Details by the Empty IncumbentSupplierName and PaSupplierName")
	    public void getBenchmarkDetailsByEmptyIncumbentSupplierNameAndPaSupplierName() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint.getBenchMarkDetailsByEmptyIncumbentSupplierNameAndValidPaSupplierName();
	    }

	    @Then("IncumbentSupplierName can not be empty for IncumbentSupplierName and PaSupplierName Api error is received")
	    public void IncumbentSupplierNameCanNotBeEmptyForIncumbentSupplierNameAndPaSupplierNameApiErrorIsReceived() {
	        logResponse("400 - IncumbentSupplierName ForIncumbentSupplierNamePaSupplierName can not be empty error is received.");
	        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
	    }

	    // 400 - valid incumbentsuppliername, Empty PaSupplierName
	    @When("Get the BenchMarkDetails list with the valid IncumbentSupplierName and Empty PaSupplierName")
	    public void getBenchmarkDetailslistWithTheValidIncumbentSupplierNameandEmptyPaSupplierName() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint.getBenchMarkDetailsByValidIncumbentSupplierNameAndEmptyPaSupplierName();
	    }

	    @Then("Empty PaSupplierName for BenchMark Details with IncumbentSupplierName and PaSupplierName Api  error received")
	    public void EmptyPaSupplierNameForBenchMarkDetailsWithIncumbentSupplierNameAndPaSupplierNameApiErrorReceived() {
	        logResponse("400 -  PaSupplierName cannot be empty.");
	        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
	    }

	 // 400 - Empty incumbentsuppliername, Empty PaSupplierName
	    @When("Get the BenchMarkDetails list with the Empty IncumbentSupplierName and Empty PaSupplierName")
	    public void getBenchmarkDetailslistWithTheEmptyIncumbentSupplierNameandEmptyPaSupplierName() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint.getBenchMarkDetailsByEmptyIncumbentSupplierNameAndEmptyPaSupplierName();
	    }

	    @Then("Empty PaSupplierName, IncumbentSupplierName for BenchMark Details  error received")
	    public void EmptyPaSupplierNameIncumbentSupplierNameForBenchMarkDetailsErrorReceived() {
	        logResponse("400 - IncumbentSupplierName and PaSupplierName cannot be empty.");
	        Assert.assertEquals("Expected 400 is not recieved", 400,response.getStatusCode());
	    }
	    //500 serverdown error for BenchMarkDetails by IncumbentSupplierName and PaSupplierName API
	    @When("Get the 500 serverdown error for BenchMarkDetails by IncumbentSupplierName and PaSupplierName API")
	    public void GetThe500ServerdownErrorForBenchMarkDetailsByIncumbentSupplierNameAndPaSupplierNameAPI() {
	        // 
	        response = GetBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameEndpoint.getBenchMarkDetailsByIncumbentSupplierNameAndPaSupplierName();
	    }

	    @Then("verify 500 serverdown response for BenchMarkDetails by IncumbentSupplierName and PaSupplierName API is received")
	    public void Verify500ServerdownResponseForBenchMarkDetailsByIncumbentSupplierNameAndPaSupplierNameAPIIsReceived() {
	        int status = response.getStatusCode();
	        Assert.assertEquals("Expected HTTP 500 but got: " + status, 500, status);
	    }
	}


