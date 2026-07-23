package AmazonTask;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PageRepository.VerifyCartPagePage;




public class VerifyCartPage {
	
        WebDriver driver;
        VerifyCartPagePage page;
	    Properties prop;

	    @BeforeMethod
	    public void setup() throws Exception {

	        prop = new Properties();
	        FileInputStream fis =
	                new FileInputStream("src/test/resources/AmazonData.properties");
	        prop.load(fis);

	        driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        driver.manage().window().maximize();
	        driver.get(prop.getProperty("url"));

	        page = new VerifyCartPagePage(driver);
	    }

	    @Test
	    public void verifyCartPage() {

	        page.getSearchTF().sendKeys(prop.getProperty("searchBook"));
	        page.getSearchBtn().click();

	        page.getAddToCartBtn().click();
	        page.getCartIcon().click();

	        String actualText = page.getFreeDeliveryMsg().getText();
	        System.out.println(actualText);

	        Assert.assertTrue(
	                actualText.contains(prop.getProperty("freeDeliveryText")),
	                "Free delivery message not displayed"
	        );
	    }

	    @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }
	}


	
	