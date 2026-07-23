Feature: Get Product Specifications by supplier and item number functionality

@test1
  Scenario: 200 success scenario with itemnumber and supplier
    When Get the product specifications by the item number and supplier
    Then list of all product specifications by item number and supplier are received
       
@test2
  Scenario: 404 not found scenario with valid supplier and invalid item number
   When Get the product specifications list with the valid supplier and invalid item number
   Then item number for product specifications not found error received
     
  @test3
   Scenario: 400 bad request scenario
   When Get the product specifications list with missing mandatory data
   Then mandatory data missing for product specifications error is received
   
   @test4
   Scenario: 400 bad request scenario
   When Get the product specifications list with valid supplier empty product number
   Then product number for product specifications cannot be empty error is received
   
   @test5
   Scenario: 400 bad request scenario
   When Get the product specifications list with empty supplier valid product number
   Then Supplier cannot be empty for product specifications error is received
   
   @test6
   Scenario: 400 bad request scenario
   When Get the product specifications list with empty supplier empty product number
   Then Supplier and Product Number for Product Specifications cannot be empty error is received
   
   @test7
   Scenario: 404 not found scenario with invalid supplier and valid item number
   When Get the product specifications list with invalid supplier and valid item number
   Then supplier and item number for specification is not found error is received
   
   @test8
   Scenario: 404 not found scenario with invalid supplier and invalid item number
   When Get the product specifications list with invalid supplier and invalid item number
   Then given supplier and item number for product specifications not found error is received
   
  @test9
   Scenario: To test 500 server error for product details by suppliersku api
   When Get the 500 serverdown error for product specifications by supplieritemnumber api
   Then verify 500 serverdown response for product specifications by supplieritemnumber api is received
    
   
   
   