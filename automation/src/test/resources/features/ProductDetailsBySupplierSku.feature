Feature: Get Product Details By Supplier SKU
  
  # ---------------------------------------------------------
  # VALID SCENARIOS
  # ---------------------------------------------------------

 @test1
  Scenario: Product number equals item number and supplier exists in product master and product match
    When product number equals item number and supplier exists in product master and product match
    Then validate product details for item number and supplier exist in master and match

 @test2
  Scenario: Product number equals manufacturer number and supplier exists in product master and product match
    When product number equals manufacturer number and supplier exists in product master and product match
    Then validate product details for manufacturer number and supplier exist in master and match

 @test3
  Scenario: Product number equals item number and supplier exists in product master but not in product match
    When product number equals item number and supplier exists in product master but not in product match
    Then validate product details for item number and supplier exists in master but not match

 @test4
  Scenario: Product number equals manufacturer number and supplier exists in product master but not in product match
    When product number equals manufacturer number and supplier exists in product master but not in product match
    Then validate product details for manufacturer number and supplier exists in master but not match

 @test5
  Scenario: Product number equals item number and supplier exists in product match but not in product master
    When product number equals item number and supplier exists in product match but not in product master
    Then validate product details for item number and supplier exists in match but not master

 @test6
  Scenario: Product number equals manufacturer number and supplier exists in product match but not in product master
    When product number equals manufacturer number and supplier exists in product match but not in product master
    Then validate product details for manufacturer number and supplier exists in match but not master

  # ---------------------------------------------------------
  # INVALID SCENARIOS (404)
  # ---------------------------------------------------------

  @test7
  Scenario: Invalid product number or supplier does not exist
    When product number or manufacturer number and supplier do not exist
    Then invalid product number or supplier error is received

  @test8
  Scenario: Matched supplier part number exists in match but not in master and supplier not found
    When product number or manufacturer number exists in match but not in master and matched supplier part number and supplier not exist
    Then matched supplier part number and supplier not found error is received

    
  @test9
  Scenario: Product number exists but supplier does not exist in product master or product match
    When product number or manufacturer number exists but supplier does not in product master product match
    Then error is received indicating supplier does not exist

  # ---------------------------------------------------------
  # MISSING / EMPTY MANDATORY DATA (400)
  # ---------------------------------------------------------

  @test10
  Scenario: Missing mandatory product number and supplier
    When get product details with missing mandatory data for supplier and product number
    Then missing mandatory for product details by supplier and product number error is received

  @test11
  Scenario: Empty product number
    When get product details with empty product number for product details by supplier and product number
    Then empty product number for product details by supplier and product number error is received

  @test12
  Scenario: Empty supplier
    When get product details with empty supplier for product details by supplier and product number
    Then empty supplier for product details by supplier and product number error is received

  @test13
  Scenario: Empty product number and supplier
    When get product details with empty product number and supplier
    Then empty product number and supplier error is received
