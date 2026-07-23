Feature: Get Benchmark Details by IncumbentSupplierName functionality

@test1
  Scenario: Get Benchmark Details by IncumbentSupplierName should return 200
    When Get BenchMarkDetails By IncumbentSupplierName
    Then list of all BenchMarkDetails By IncumbentSupplierName are received
    
@test2
  Scenario: Get Benchmark Details by Invalid IncumbentSupplierName should return 404
    When Get the Benchmark Details list with invalid IncumbentSupplierName 
    Then Benchmark Details with IncumbentSupplierName not found error is received
    
   
 @test3
  Scenario: 400 missing mandatory field
   When Get Benchmark Details list By IncumbentSupplierName with missing mandatory xcorrelation id
   Then Bad request error for BenchMarkDetails By IncumbentSupplierName is received
   
  @test5
  Scenario: To test No DuplicateBenchmark Details
  When Get the duplicate BenchmarkDetails by IncumbentSupplierName list
  Then list of duplicate Benchmark Details by IncumbentSupplierName received
  
  @test4
  Scenario: 400 IncumbentSupplierName Cannot be empty
  When Get the Benchmark Details list with empty IncumbentSupplierName
  Then IncumbentSupplierName cannot be empty error is received
  
  @test6
  Scenario: To test server error
  When Get the 500 server error from Benchmark Details by IncumbentSupplierName api
  Then server error from BenchmarkDetails by IncumbentSupplierName api received
  
  