Feature: Get Benchmark Details by IncumbentSupplierName And PaSupplierName functionality

@test1
  Scenario: Get Benchmark Details by IncumbentSupplierName And PaSupplierName should return 200
    When Get the Benchmark Details by the IncumbentSupplierName and PaSupplierName
    Then list of all Benchmark Details by the IncumbentSupplierName and PaSupplierName are received
    
@test2
  Scenario: Get Benchmark Details by valid IncumbentSupplierName And invalid PaSupplierName should return 404
    When Get the BenchMarkDetails list with the valid IncumbentSupplierName and invalid PaSupplierName
    Then PaSupplierName for BenchMarkDetails with IncumbentSupplierName and PaSupplierName Api are not found error received
    
   
 @test3
  Scenario: 400 missing mandatory field
   When Get the BenchMarkDetails list by IncumbentSupplierName and PaSupplierName with missing mandatory data
   Then mandatory data missing for BenchMarkDetails list by IncumbentSupplierName and PaSupplierName error is received
   
  @test4
  Scenario: 404 - invalid incumbentsuppliername, valid PaSupplierName
  When Get the BenchMarkDetails list with invalid IncumbentSupplierName and valid PaSupplierName
  Then IncumbentSupplierName  for BenchMarkDetails with IncumbentSupplierName and PaSupplierName Api is not found error is received
  
  @test5
  Scenario: 404 - invalid incumbentsuppliername and invalid PaSupplierName
  When Get the BenchMarkDetails list with invalid incumbent supplier name and invalid PaSupplierName
  Then Invalid IncumbentSupplierName and InvalidPaSupplierName  error is received
  
  @test6
  Scenario: 400 - empty incumbentsuppliername and  PaSupplierName
  When Get the Benchmark Details by the Empty IncumbentSupplierName and PaSupplierName
  Then IncumbentSupplierName can not be empty for IncumbentSupplierName and PaSupplierName Api error is received
  
  
  @test7
  Scenario: 400 - valid incumbentsuppliername, Empty PaSupplierName
  When Get the BenchMarkDetails list with the valid IncumbentSupplierName and Empty PaSupplierName
  Then Empty PaSupplierName for BenchMark Details with IncumbentSupplierName and PaSupplierName Api  error received
  
  
  @test8
  Scenario: 400 - Empty incumbentsuppliername, Empty PaSupplierName
  When Get the BenchMarkDetails list with the Empty IncumbentSupplierName and Empty PaSupplierName
  Then Empty PaSupplierName, IncumbentSupplierName for BenchMark Details  error received
  
  
  @test9
  Scenario: 500 serverdown error for BenchMarkDetails by IncumbentSupplierName and PaSupplierName API
  When Get the 500 serverdown error for BenchMarkDetails by IncumbentSupplierName and PaSupplierName API
  Then verify 500 serverdown response for BenchMarkDetails by IncumbentSupplierName and PaSupplierName API is received
  
  
  
  
  