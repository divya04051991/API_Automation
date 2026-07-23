package AmazonTask;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageRepository.IncreaseQtyFromCartPage;

public class IncreaseQtyFromCart {
	
	    @Test
	    public void verifyIncreaseQuantityFromCart() throws Exception {

	        // Load properties
	        Properties prop = new Properties();
	        InputStream is = getClass()
	                .getClassLoader()
	                .getResourceAsStream("AmazonData.properties");
	        prop.load(is);

	        // Launch browser
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	        
	        driver.get(prop.getProperty("url"));

	        IncreaseQtyFromCartPage cartPage = new IncreaseQtyFromCartPage(driver);

	        // Search book
	        cartPage.getSearchTF().sendKeys(prop.getProperty("searchBook"));
	        cartPage.getSearchBtn().click();

	        // Add to cart
	        cartPage.getAddToCartBtn().click();

	        // Navigate to cart
	        cartPage.getCartIcon().click();

	        // Increase quantity
	        cartPage.getIncreaseQtyBtn().click();

	        // Verification
	        Assert.assertTrue(cartPage.getQtyLabel().isDisplayed(),
	                "Quantity not updated successfully");

	        System.out.println(cartPage.getQtyLabel().getText());

	        driver.quit();
	    }
	}


