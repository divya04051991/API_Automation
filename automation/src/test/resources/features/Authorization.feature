Feature: Get Authorization Token

@test1
  Scenario: 200 - Success Scenario for DSSI
    When Generate token for DSSI application
    Then DSSI token is successfully generated
    
@test2
  Scenario: 200 - Success Scenario for IAM
    When  Generate token for IAM application
    Then IAM token is successfully generated
    
   
 @test3
  Scenario: 200 - Success Scenario for ProductAnalytics
   When Generate token for ProductAnalytics application
   Then ProductAnalytics token is successfully generated
   
  @test4
  Scenario: 400 - Missing mandatory fields
  When Generate token request with missing mandatory fields
  Then Bad request error for token generation is received
  
  @test5
  Scenario: 401 - Invalid credentials
  When Generate token request with invalid credentials
  Then Unauthorized error for token generation is received
  
  @test6
  Scenario: 500 - Internal server error
  When Generate token and internal server error occurs
  Then Internal server error for token generation is received