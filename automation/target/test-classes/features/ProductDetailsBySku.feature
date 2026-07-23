Feature: Get Product Details By SKU
  

  # -----------------------------------------------------------
  #                 VALID 200 SUCCESS SCENARIOS
  # -----------------------------------------------------------

 @test1
  Scenario: Product number equals item number and exists in product master and product match
    When product number equals item number and exists in product master and product match
    Then validate product details for item number exist in master and match

 @test2
  Scenario: Product number equals manufacturer number and exists in product master and product match
    When product number equals manufacturer number and exists in product master and product match
    Then validate product details for manufacturer number exist in master and match
    
 @test3
  Scenario: Product number equals item number and exists in product master but not in product match
    When product number equals item number and exists in product master but not in product match
    Then validate product details when item number exists in master but not match

 @test4
  Scenario: Product number equals manufacturer number and exists in product master but not in product match
    When product number equals manufacturer number and exists in product master but not in product match
    Then validate product details when manufacturer number exists in master but not match
 
 @test5
  Scenario: Product number equals item number and exists in product match but not in product master
    When product number equals item number and exists in product match but not in product master
    Then validate product details when item number exists in match but not master
    
 @test6
  Scenario: Product number equals manufacturer number and exists in product match but not in product master
    When product number equals manufacturer number and exists in product match but not in product master
    Then validate product details when manufacturer number exists in match but not master

  # -----------------------------------------------------------
  #                        404 ERRORS
  # -----------------------------------------------------------
  
 @test7
  Scenario: Product number or manufacturer number does not exist in product master or product match
    When product number or manufacturer number does not exist in product master or product match
    Then invalid product number or manufacturer number error is received
    
 @test8
  Scenario: Matched supplier part number not found in product master although item number exists in product match
    When matched supplier part number is not found in product master although itemnumber exists in product match
    Then matched supplier part number not found error is received
    
 @test9
  Scenario: Product number equals matched supplier part number directly existing in product master
    When product number equals matched supplier part number directly exist in product master
    Then product details for direct matched supplier part number error received

  # -----------------------------------------------------------
  #                        400 ERRORS
  # -----------------------------------------------------------

 @test10
  Scenario: Missing mandatory data for product details by SKU
    When get product details with missing mandatory data for product details by sku
    Then missing mandatory for product details error by sku received

 @test11
  Scenario: Empty product number
    When get product details with empty product number
    Then product number cannot be empty error is received
