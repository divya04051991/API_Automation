Feature: Get suppliers by supplier name functionality

@test1
  Scenario: Get the suppliers list by name should return 200
    When Get the suppliers by name
    Then list of all suppliers by name are received
    
@test2
  Scenario: Get the suppliers list with invalid name should return 404
    When Get the suppliers list with invalid name
    Then supplier not found error is received
    
   
 @test3
  Scenario: To test 400 bad request
   When Get the suppliers list with missing mandatory xcorrelation id
   Then Bad request error for supplier name is received
   
  @test4
  Scenario:To test 400 empty data request
  When Get the suppliers list with empty supplier name
  Then supplier name cannot be empty message is received
  
  @test5
  Scenario: To test No DuplicateSuppliers
  When Get the duplicate suppliers by name list
  Then list of duplicate suppliers by name received
  
  @test6
  Scenario: To test server error
  When Get the 500 server error from supplier api
  Then server error from supplier api received
  
  @test7
  Scenario: 200 success scenario with supplier exist in supplier variance but not in supplier table
  When Get the suppliers list with name in supplier variance but not in supplier
  Then supplier details with supplier variance is received
  
  