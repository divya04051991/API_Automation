package com.ds.stepdefs;

import org.testng.asserts.SoftAssert;
import com.ds.stepdefs.suppliers.GetProductDetailsBySkuSteps;
import com.ds.stepdefs.suppliers.GetProductDetailsBySupplierSkuSteps;
import com.ds.stepdefs.suppliers.GetSupplierByCategorySteps;
import com.ds.stepdefs.suppliers.GetSupplierByNameSteps;
import com.ds.stepdefs.suppliers.GetSuppliersSteps;
import com.ds.support.BasePage;
import com.ds.support.ConfigFileReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends BasePage {
	public static SoftAssert softAssert; 
		 
		@Before(order = 1)
		public void setup_Browser(Scenario scenario) throws Exception {
			GetSuppliersSteps.scenario = scenario;
			
			GetSupplierByNameSteps.scenario = scenario;
			GetSupplierByCategorySteps.scenario = scenario;
			GetProductDetailsBySkuSteps.scenario = scenario; 
			GetProductDetailsBySupplierSkuSteps.scenario = scenario; 
			
			//load properties file
			scenario.log("Loading properties file");
			loadConfigFileReader();
		}
	 
		private void loadConfigFileReader() {
			new ConfigFileReader();
		}
	 
	 
		@Before(order = 2)
		public void startScenario(Scenario sc) {
			softAssert = new SoftAssert();
			sc.log("-------------Start of Scenario -- " + sc.getName() + "-------------");
		}
	 
		@After(order=4)
		public void afterScenario(Scenario sc) {
			if (sc.isFailed()) {
				sc.log("-------------End of Scenario -- " + sc.getName() + "-------------");
			}
		}
	 
		@After(order = 3)
		public void finishScenario(Scenario sc) {
			sc.log("-------------End of Scenario -- " + sc.getName() + "-------------");
		}
	}

