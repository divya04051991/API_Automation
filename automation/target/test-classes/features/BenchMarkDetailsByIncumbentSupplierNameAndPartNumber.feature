Feature: Get Benchmark Details by IncumbentSupplierName And PartNumber functionality

@test1
  Scenario: Get Benchmark Details by IncumbentSupplierName And PartNumber should return 200
    When Get the Benchmark Details by the IncumbentSupplierName and PartNumber
    Then list of all Benchmark Details by the IncumbentSupplierName and PartNumber are received
    
@test2
  Scenario: Get Benchmark Details by valid IncumbentSupplierName And invalid PartNumber should return 404
    When Get the BenchMarkDetails list with the valid IncumbentSupplierName and invalidPartNumber
    Then PartNumber for BenchMarkDetails with IncumbentSupplierName and PartNumber Api are not found error received
    
   
 @test3
  Scenario: 400 missing mandatory field
   When Get the BenchMarkDetails list by IncumbentSupplierName and PartNumber with missing mandatory data
   Then mandatory data missing for BenchMarkDetails list by IncumbentSupplierName and PartNumber error is received
   
  @test4
  Scenario: 404 - invalid incumbentsuppliername, valid matchtype
  When Get the BenchMarkDetails list with invalid IncumbentSupplierName and valid PartNumber
  Then IncumbentSupplierName  for BenchMarkDetails with IncumbentSupplierName and PartNumber Api is not found error is received
  
  @test5
  Scenario: 404 - invalid incumbentsuppliername and invalid partnumber
  When Get the BenchMarkDetails list with invalid incumbent supplier name and invalid partnumber
  Then Invalid IncumbentSupplierName and InvalidPartNumber  error is received
  
  @test6
  Scenario: 400 - empty incumbentsuppliername and  partnumber
  When Get the Benchmark Details by the Empty IncumbentSupplierName and PartNumber
  Then IncumbentSupplierName can not be empty for IncumbentSupplierName and PartNumber Api error is received
  
  
  @test7
  Scenario: 400 - valid incumbentsuppliername, Empty partnumber
  When Get the BenchMarkDetails list with the valid IncumbentSupplierName and Empty Part Number
  Then Empty PartNumber for BenchMark Details with IncumbentSupplierName and PartNumber Api  error received
  
  
  @test8
  Scenario: 400 - Empty incumbentsuppliername, Empty partnumber
  When Get the BenchMarkDetails list with the Empty IncumbentSupplierName and Empty partnumber
  Then Empty partnumber, IncumbentSupplierName for BenchMark Details  error received
  
  
  
  @test9
  Scenario: 500 serverdown error for BenchMarkDetails by IncumbentSupplierName and PartNumber API
  When Get the 500 serverdown error for BenchMarkDetails by IncumbentSupplierName and PartNumber API
  Then verify 500 serverdown response for BenchMarkDetails by IncumbentSupplierName and PartNumber API is received
  
  
  
  
  