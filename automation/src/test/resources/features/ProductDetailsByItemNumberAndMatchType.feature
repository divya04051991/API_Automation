Feature: Get product details by Item Number and MatchType
  This feature validates product details retrieval based on item number and match type.

  # -------------------------------------------------------
  # POSITIVE SCENARIOS
  # -------------------------------------------------------

  @test1
  Scenario: Get the product details with matchstatus active and matched supplier part exists in product master
    When Get the product details by item number and matchtype with matchstatus active and matched supplier part no. exist in productmaster
    Then List of products with matchstatus active are received

  @test2
  Scenario: Get the product details with matchstatus approved and matched supplier part exists in product master
    When Get the product details by item number and matchtype with matchstatus approved matched supplier part no. exist in productmaster
    Then List of products with matchstatus approved are received


  @test3
  Scenario: Valid matchtype and item number but matched supplier part number equals manufacturer number in product master
    When Get product details with valid matchtype, valid item number, matched supplier part number equals manufacturer number in product master
    Then Products are received for supplier part equals manufacturer number

  @test4
  Scenario: Item number exists in product master but not in product match
    When Get the product details by item number existing in product master but not in product match
    Then List of products for item number in product master but not in product match are received

  # -------------------------------------------------------
  # NEGATIVE SCENARIOS — 404 NOT FOUND
  # -------------------------------------------------------

@test5
  Scenario: Get the product details with matchstatus other than active and approved
    When Get the product details by item number and matchtype with matchstatus other than active and approved
    Then List of products with matchstatus other than active and approved are received
    
 @test6   
   Scenario: product details by item number existing in product master but not in product match
   When Get the product details by item number existing in product master but not in product match
   Then List of products for item number in product master but not in product match are received
   
  @test7
  Scenario: Valid matchtype and item number but matched supplier part number not in product master
    When Get product details with valid matchtype, valid item number, matched supplier part number not in product master
    Then Products are received for supplier part not in product master

  @test8
  Scenario: Item number does not exist in product master
    When Get product details with valid matchtype and item number not exist in product master
    Then Item number not found error is received

  @test9
  Scenario: Invalid matchtype with valid item number
    When Get product details with invalid matchtype and valid item number
    Then Matchtype not found error is received

  @test10
  Scenario: Invalid matchtype and item number not exist in product master
    When Get product details with invalid matchtype and item number not exist in product master
    Then Matchtype and item number not found error is received

  # -------------------------------------------------------
  # MISSING / EMPTY FIELDS — 400 BAD REQUEST
  # -------------------------------------------------------

  @test11
  Scenario: Missing mandatory data
    When Get product details with missing mandatory data
    Then Mandatory data missing error is received

  @test12
  Scenario: Empty item number
    When Get product details with empty item number
    Then Error for empty item number is received

  @test13
  Scenario: Empty matchtype
    When Get product details with empty matchtype
    Then Error for empty matchtype is received

  @test14
  Scenario: Empty item number and empty matchtype
    When Get product details with empty item number and matchtype
    Then Error for empty item number and matchtype is received
