Feature: Get productprices by productno. and pricetype functionality

@test1
  Scenario: 200 success scenario with itemno and pricetype
    When Get the product prices with itemno and pricetype
    Then list of all product prices with itemno are received
    
 @test2
  Scenario: 200 success scenario with manufacturerno and pricetype
    When Get the product prices with manufacturerno and pricetype
    Then list of all product prices with manufacturerno are received
@test3
  Scenario: 404 not found with invalid itemno and valid pricetype 
    When Get the product prices with invalid itemno and valid pricetype
    Then list of all product prices with invalid itemno and valid pricetype are received
    
@test4
  Scenario: 404 not found with invalid manufacturerno and valid pricetype 
    When Get the product prices with invalid manufacturerno and valid pricetype
    Then list of all product prices with invalid manufacturerno and valid pricetype are received
@test5
  Scenario: 200  with valid itemno and invalid pricetype 
   When Get the product prices with valid itemno and invalid pricetype
   Then list of all product prices with valid itemno and invalid pricetype are received
   
 @test6
  Scenario: 200  with valid manufacturerno and invalid pricetype
   When Get the product prices with valid manufacturerno and invalid pricetype
   Then list of all product prices with valid manufacturerno and invalid pricetype are received
   
 @test7
  Scenario: 404 not found with invalid productno and invalid pricetype
   When Get the product prices with invalid productno and invalid pricetype
   Then list of all product prices with invalid productno and invalid pricetype are received
   
 @test8
   Scenario: 400 bad request scenario
   When Get the product prices list with missing mandatory data
   Then mandatory data missing for product prices error is received
   
 @test9
   Scenario: To test 500 server error for product prices api
   When Get the 500 serverdown error for product prices api
   Then verify 500 serverdown response for product prices api is received
   
   