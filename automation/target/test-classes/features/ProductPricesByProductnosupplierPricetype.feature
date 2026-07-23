Feature: Get productprices by productno. supplier and pricetype functionality

@test1
  Scenario: 200 success scenario with itemno, supplier and pricetype
    When Get the product prices with itemno supplier and pricetype
    Then list of all product prices with itemno supplier and pricetype are received
    
 @test2
  Scenario:200 success scenario with manufacturerno  supplier and pricetype 
    When Get the product prices with manufacturerno supplier and pricetype
    Then list of all product prices with manufacturerno supplier and pricetype are received
@test3
  Scenario: 404 not found with InvalidItemnumber ValidSupplier and ValidPriceType 
    When Get the product prices with InvalidItemnumber ValidSupplier and ValidPriceType
    Then list of all product prices with InvalidItemnumber ValidSupplier and ValidPriceType  are received
    
@test4
  Scenario: 404 not found with validitemnumber and invalidsupplier validpricetype
    When Get the product prices with validitemnumber and invalidsupplier validpricetype
    Then list of all product prices with validitemnumber and invalidsupplier validpricetype are received
@test5
  Scenario: 200 with validitemnumber and validsupplier invalidpricetype 
   When Get the product prices with validitemnumber and validsupplier invalidpricetype
   Then list of all product prices with validitemnumber and validsupplier invalidpricetype are received
   
 @test6
  Scenario: 404 not found with Invalid Itemnumber and Invalidsupplier validPriceType
   When Get the product prices with Invalid Itemnumber and Invalidsupplier validPriceType
   Then list of all product prices with invalid itemnumber_and_invalidsupplier_validpricetype are received
   
 @test7
  Scenario: 404 not found with Invalid Itemnumber and validsupplier InvalidPriceType
   When Get the product prices with Invalid Itemnumber and validsupplier InvalidPriceType
   Then list of all product prices with Invalid Itemnumber and validsupplier InvalidPriceType are received
   
 @test8
   Scenario:404 not found with valid Itemnumber and Invalidsupplier InvalidPriceType 
   When Get the product prices with valid Itemnumber and Invalidsupplier InvalidPriceType
   Then list of all product prices with Invalid Itemnumber and validsupplier InvalidPriceType are received
   
   @test9
   Scenario:404 not found with Invalid Itemnumber and invalidsupplier InvalidPriceType
   When Get the product prices with Invalid Itemnumber and invalidsupplier InvalidPriceType
   Then list of all product prices with Invalid Itemnumber and invalidsupplier InvalidPriceType are received
   
   @test10
   Scenario:404 not found with Invalid Manufacturernumber ValidSupplier and ValidPriceType
   When Get the product prices with Invalid Manufacturernumber ValidSupplier and ValidPriceType
   Then list of all product prices with Invalid Manufacturernumber ValidSupplier and ValidPriceType are received
   
   @test11
   Scenario:404 not found with valid manufacturernumber and invalid supplier validpricetype
   When Get the product prices with valid manufacturernumber and invalid supplier validpricetype
   Then list of all product prices with Invalid Manufacturernumber ValidSupplier and ValidPriceType are received
   
   @test12
   Scenario:404 not found with Invalid manufacturernumber and Invalidsupplier validPriceType
   When Get the product prices with Invalid manufacturernumber and Invalidsupplier validPriceType
   Then list_of_all_product_prices_with_Invalid_Manufacturernumber_invalidSupplier_and_ValidPriceType_are_received
   
   @test13
   Scenario:200 with valid manufacturernumber and validsupplier InvalidPriceType
   When Get the product prices with validmanufacturernumber and validsupplier invalidpricetype
   Then list of all product prices with valid Manufacturernumber validSupplier and invalidPriceType are received
   
   @test14
   Scenario:404 not found with Invalid manufacturernumber and validsupplier Invalid PriceType
   When Get the product prices with Invalid manufacturernumber and validsupplier InvalidPriceType
   Then list_of_all_product_prices_with_Invalid_Manufacturernumber_and_validsupplier_InvalidPriceType_are_received
   
   @test15
   Scenario:404 not found with Invalid manufacturernumber and Invalidsupplier InvalidPriceType
   When Get the product prices with Invalid manufacturernumber and Invalidsupplier InvalidPriceType
   Then list of all product prices with valid manufacturernumber and Invalidsupplier InvalidPriceType are received
   
   @test16
   Scenario:400 bad request scenario
   When Get the product prices with supplier productno list with missing mandatory data
   Then mandatory data missing for product prices supplier productno error is received
   
 @test17
   Scenario: To test 500 server error for product prices with productno supplier api
   When Get the 500 serverdown error for product prices with productno supplier api
   Then verify 500 serverdown response for product prices with productno supplier api is received
   
   