
  package com.ds.runner;
  
  import org.junit.runner.RunWith;
  
  import io.cucumber.junit.Cucumber; import io.cucumber.junit.CucumberOptions;
  
  @RunWith(Cucumber.class)
  
  @CucumberOptions(plugin = { "pretty", "junit:target/cucumber.xml",
  "html:target/cucumber-reports.html" }, features =
  "src/test/resources/features/ProductDetailsByItemNumberAndMatchType.feature", glue = "com.ds.stepdefs",
  tags =
  "@test1 or @test2 or @test3 or @test4 or @test5 or @test6 or @test7 or @test8 or @test9 or @test10 or @test11 or @test12 or @test13 or @test14") public class TestRunner {
  
  }
 