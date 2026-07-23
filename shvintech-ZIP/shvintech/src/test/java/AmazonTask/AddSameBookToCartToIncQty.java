package AmazonTask;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageRepository.AddSameBookToCartToIncQtyPage;
public class AddSameBookToCartToIncQty {
	
	    @Test
	    public void verifyAddSameBookIncreaseQty() throws Exception {

	        // Load properties file
	        Properties prop = new Properties();
	        InputStream is = getClass()
	                .getClassLoader()
	                .getResourceAsStream("AmazonData.properties");
	        prop.load(is);

	        // Launch browser
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	        // Open Amazon
	        driver.get(prop.getProperty("url"));

	        AddSameBookToCartToIncQtyPage page = new AddSameBookToCartToIncQtyPage(driver);

	        // Search book
	        page.getSearchTF().sendKeys(prop.getProperty("bookName"));
	        page.getSearchBtn().click();

	        // Add book first time
	        page.getAddToCartBtn().click();

	        // Add same book second time
	        page.getClickIncrBtn().click();

	        // Go to cart
	        page.getCartIcon().click();

	        // Verify quantity increased
	        String qty = page.getQuantityText().getText();
	        System.out.println("Quantity in cart: " + qty);

	        Assert.assertTrue(Integer.parseInt(qty) >= 2,"Quantity did not increase");

	        driver.quit();
	    }
	}



