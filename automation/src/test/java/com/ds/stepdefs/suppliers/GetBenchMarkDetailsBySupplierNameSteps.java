package com.ds.stepdefs.suppliers;

	import static org.junit.Assert.assertTrue;

	import java.util.Arrays;
	import java.util.HashMap;
	import java.util.List;
	import java.util.Map;

	import org.junit.Assert;

	import com.ds.Endpoints.GetBenchMarkDetailsByIncumbentSupplierNameEndpoint;
import com.ds.Endpoints.GetBenchMarkDetailsBySupplierNameEndpoint;
import com.ds.Endpoints.GetBenchMarkdetailsByBenchMarkIdEndpoint;
	import com.ds.apiEngine.RestResponse;

	import io.cucumber.java.Before;
	import io.cucumber.java.Scenario;
	import io.cucumber.java.Status;
	import io.cucumber.java.en.Then;
	import io.cucumber.java.en.When;

	public class GetBenchMarkDetailsBySupplierNameSteps {
		public static Scenario scenario;
	    private static RestResponse response;
	    private static Status statusCode;
	    private List<String> expectedKeys = Arrays.asList("benchmarkId","paProductDescription","paSupplierName");
	    private HashMap<String, HashMap<String, String>> actualValues = new HashMap<>();
	    private int expectedTotalElements = 955;
	    @Before
	    public void beforeScenario(Scenario scenario) {
	        GetBenchMarkDetailsBySupplierNameSteps.scenario = scenario;
	    }
	//200 success scenario
	    @When("Get BenchMarkDetails By SupplierName")
	    public void getTheBenchMarkDetailsBySupplierName() {
	        response = GetBenchMarkDetailsBySupplierNameEndpoint.getBenchMarkDetailsByValidSupplierName();
	    }

	    @Then("list of all BenchMarkDetails By SupplierName are received")
	    public void listOfBenchMarkDetailsBySupplierNameAreReceived() {
	        scenario.log("Status Code: " + response.getStatusCode());
	        scenario.log("Response Body: " + response.getContent());

	        actualValues = GetBenchMarkDetailsBySupplierNameEndpoint.getBenchMarkDetailsListValues(response);
	        for (Map.Entry<String, HashMap<String, String>> entry : actualValues.entrySet()) {
	            String SupplierName = entry.getKey();
	            HashMap<String, String> benchmarkData = entry.getValue();

	            for (String expectedKey : expectedKeys) {
	                assertTrue(
	                    "Benchmarkdetails with SupplierName " + SupplierName + " is missing expected key: " + expectedKey,
	                    benchmarkData.containsKey(expectedKey)
	                );
	            }
	        }

	        scenario.log("All Benchmarkdetails contain the expected keys: " + expectedKeys);
	    }

	        
	    

	    // 404 - not found
	    @When("Get the Benchmark Details list with invalid SupplierName")
	    public void getBenchmarkDetailsWithInvalidSupplierName() {
	        response = GetBenchMarkDetailsBySupplierNameEndpoint.getBenchMarkDetailsByInValidSupplierName();
	    }

	    @Then("Benchmark Details with SupplierName not found error is received")
	    public void BenchmarkDetailsWithwithSupplierNameNotFoundErrorIsReceived() {
	        scenario.log("Status Code: " + response.getStatusCode());
	        scenario.log("Response Body: " + response.getContent());
	        Assert.assertEquals("Expected 404 Not Found", 404, response.getStatusCode());
	    }

	 // 400- Benchmark Details not found with empty suppliername
	    @When("Get the Benchmark Details list with empty SupplierName")
	    public void getBenchmarkDetailsWithEmptySupplierName() {
	        response = GetBenchMarkDetailsBySupplierNameEndpoint.getBenchMarkDetailsByEmptySupplierName();
	    }

	    @Then("SupplierName cannot be empty error is received")
	    public void SupplierNameCannotBeEmptyErrorIsReceived() {
	        scenario.log("Status Code: " + response.getStatusCode());
	        scenario.log("Response Body: " + response.getContent());
	        Assert.assertEquals("Expected 400 Not Found", 400, response.getStatusCode());
	    }
	    
	    // 400 - missing mandatory field
	    @When("Get Benchmark Details list By SupplierName with missing mandatory xcorrelation id")
	    public void getBenchmarkDetailsBySupplierNameWithMissingMandatoryData() {
	        response = GetBenchMarkDetailsBySupplierNameEndpoint.getBenchMarkDetailsByMissingMandatoryData();
	    }

	    @Then("Bad request error for BenchMarkDetails By SupplierName is received")
	    public void badRequestErrorForBenchMarkDetailsBySupplierNameIsReceived() {
	        scenario.log("Status Code: " + response.getStatusCode());
	        scenario.log("Response Body: " + response.getContent());
	        Assert.assertEquals("Expected 400 Bad Request", 400, response.getStatusCode());
	    }

	    // Duplicate check
	    @When("Get the duplicate BenchmarkDetails by SupplierName list")
	    public void getDuplicateBenchmarkDetailsBySupplierName() {
	        response = GetBenchMarkDetailsBySupplierNameEndpoint.getBenchMarkDetailsByValidSupplierName();
	    }

	    @Then("list of duplicate Benchmark Details by SupplierName received")
	    public void listOfDuplicateBenchmarkDetailsbySupplierNameReceived() {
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
	    @When("Get the 500 server error from Benchmark Details by SupplierName api")
	    public void getServerErrorFromGetBenchMarkDetailsByIncumbentSupplierNameApi() {
	        response = GetBenchMarkDetailsByIncumbentSupplierNameEndpoint.getBenchMarkDetailsByValidIncumbentSupplierName(); // Assumed to trigger 500
	    }

	    @Then("server error from BenchmarkDetails by SupplierName api received")
	    public void serverErrorFromBenchmarkDetailsByIncumbentSupplierNameApiReceived() {
	        scenario.log("Status Code: " + response.getStatusCode());
	        scenario.log("Response Body: " + response.getContent());
	        Assert.assertEquals("Expected 500 Internal Server Error", 500, response.getStatusCode());
	    }

	}

