Feature: Get Benchmark Details by SupplierName functionality

@test1
  Scenario: Get Benchmark Details by SupplierName should return 200
    When Get BenchMarkDetails By SupplierName
    Then list of all BenchMarkDetails By SupplierName are received
    
@test2
  Scenario: Get Benchmark Details by Invalid SupplierName should return 404
    When Get the Benchmark Details list with invalid SupplierName 
    Then Benchmark Details with SupplierName not found error is received
    
   
 @test3
  Scenario: 400 missing mandatory field
   When Get Benchmark Details list By SupplierName with missing mandatory xcorrelation id
   Then Bad request error for BenchMarkDetails By SupplierName is received
   
  @test5
  Scenario: To test No DuplicateBenchmark Details
  When Get the duplicate BenchmarkDetails by SupplierName list
  Then list of duplicate Benchmark Details by SupplierName received
  
  @test4
  Scenario: 400 Benchmark Details not found with empty SupplierName
  When Get the Benchmark Details list with empty SupplierName
  Then SupplierName cannot be empty error is received
  
  @test6
  Scenario: To test server error
  When Get the 500 server error from Benchmark Details by SupplierName api
  Then server error from BenchmarkDetails by SupplierName api received
  
  