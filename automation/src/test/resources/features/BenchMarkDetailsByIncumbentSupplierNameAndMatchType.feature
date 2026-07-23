Feature: Get Benchmark Details by IncumbentSupplierName And MatchType functionality

@test1
  Scenario: Get Benchmark Details by IncumbentSupplierName And MatchType should return 200
    When Get the Benchmark Details by the IncumbentSupplierName and MatchType
    Then list of all Benchmark Details by the IncumbentSupplierName and MatchType are received
    
@test2
  Scenario: Get Benchmark Details by valid IncumbentSupplierName And invalid MatchType should return 404
    When Get the BenchMarkDetails list with the valid IncumbentSupplierName and invalidMatchType
    Then MatchType for BenchMark Details with IncumbentSupplierName and MatchType Api are not found error received
    
   
 @test3
  Scenario: 400 missing mandatory field
   When Get the BenchMarkDetails list by IncumbentSupplierName and MatchType with missing mandatory data
   Then mandatory data missing for BenchMarkDetails list by IncumbentSupplierName and MatchType error is received
   
  @test4
  Scenario: 404 - invalid incumbentsuppliername, valid matchtype
  When Get the BenchMarkDetails list with invalid IncumbentSupplierName and valid MatchType
  Then IncumbentSupplierName  for BenchMarkDetails with IncumbentSupplierName and MatchType Api is not found error is received
  
  @test5
  Scenario: 404 - invalid incumbentsuppliername and invalid matchtype
  When Get the BenchMarkDetails list with invalid incumbent supplier name and invalid matchtype
  Then Invalid IncumbentSupplierName and InvalidMatchType  error is received
  
  @test6
  Scenario: 400 - empty incumbentsuppliername and  valid matchtype
  When Get the Benchmark Details by the Empty IncumbentSupplierName and  Valid MatchType
  Then IncumbentSupplierName can not be empty for IncumbentSupplierName and MatchType Api error is received
  
  
  @test7
  Scenario: 400 - valid incumbentsuppliername, Empty Match Type
  When Get the BenchMarkDetails list with the valid IncumbentSupplierName and Empty MatchType
  Then Empty MatchType for BenchMark Details with IncumbentSupplierName and MatchType Api  error received
  
  
  @test8
  Scenario: 400 - Empty incumbentsuppliername, Empty Match Type
  When Get the BenchMarkDetails list with the Empty IncumbentSupplierName and Empty MatchType
  Then Empty MatchType, IncumbentSupplierName for BenchMark Details  error received
  
  
  
  @test9
  Scenario: 500 serverdown error for BenchMarkDetails by IncumbentSupplierName and MatchType API
  When Get the 500 serverdown error for BenchMarkDetails by IncumbentSupplierName and MatchType API
  Then verify 500 serverdown response for BenchMarkDetails by IncumbentSupplierName and MatchType API is received
  
  
  
  
  