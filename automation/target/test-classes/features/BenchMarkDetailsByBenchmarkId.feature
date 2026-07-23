Feature: Get Benchmark Details by BenchmarkId functionality

@test1
  Scenario: Get Benchmark Details by BenchmarkId should return 200
    When Get BenchMarkDetails By BenchmarkId
    Then list of all BenchMarkDetails By BenchmarkId are received
    
@test2
  Scenario: Get Benchmark Details by Invalid BenchmarkId should return 404
    When Get the Benchmark Details list with invalid Benchmarkid 
    Then Benchmark Details not found error is received
    
   
 @test3
  Scenario: 400 missing mandatory field
   When Get Benchmark Details list with missing mandatory xcorrelation id
   Then Bad request error for Benchmarkid is received
   
  @test4
  Scenario: To test No DuplicateBenchmark Details
  When Get the duplicate BenchmarkDetails by Benchmarkid list
  Then list of duplicate Benchmark Details by BenchmarkId received
  
  @test5
  Scenario:404 - benchmarkdetails not found with empty Benchmarkid
  When Get the Benchmark Details list with empty Benchmarkid
  Then BenchmarkId cannot be empty error is received
  
  @test6
  Scenario: To test server error
  When Get the 500 server error from Benchmark Details api
  Then server error from BenchmarkDetails api received
  
  