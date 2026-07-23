Feature: Get suppliers functionality

@test1
  Scenario: Get list of all suppliers
    When Get the suppliers list
    Then list of all suppliers received
    
@test2
  Scenario: Get suppliers list with invalid request should return 404
    When Get the suppliers list with invalid request
    Then request not found error is received
    
@test3  
  Scenario: To test No Duplicate Suppliers
    When Get the duplicate suppliers list
    Then list of duplicate suppliers received
    
@test4
  Scenario: To get total elements
   When Get the response for total count
   Then verify total elements in the supplier response
   
 @test5
  Scenario:To test 400 bad request
   When Get the suppliers list with bad request
   Then Bad request error is received
   
  
 @test6
 Scenario:To test 500 server error
 When Check the 500 server error response
 Then 500 server error for supplier API is received