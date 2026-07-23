Feature: Get suppliers list by category name functionality

@test1
  Scenario: Get the suppliers list by category name should return 200
    When Get the suppliers by category name
    Then list of all suppliers by category name are received
    
@test2
  Scenario: Get the suppliers list with invalid category name should return 404
    When Get the suppliers list with invalid category name
    Then supplier category not found error is received
    
   
 @test3
  Scenario: To test 400 bad request
   When Get the suppliers by category list with missing xcorrelation id
   Then mandatory data missing error is received
   
  @test4
  Scenario: To test 400 bad request 
   When Get the suppliers by category with empty category name
   Then category name cannot be empty error is received
   
 @test5
  Scenario:  To get total count
   When Get the total count of suppliers with category name
   Then verify total count of suppliers with category name received
   
   @test6
   Scenario: To test 500 server error
   When server error with category name api
   Then server error with category name api received
   
   @test7
   Scenario: To test No DuplicateSuppliers
   When Get the duplicate suppliers list with category name
   Then list of duplicate suppliers list with category name received