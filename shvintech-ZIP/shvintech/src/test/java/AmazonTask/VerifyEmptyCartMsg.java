package AmazonTask;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageRepository.VerifyEmptyCartMsgPage;

public class VerifyEmptyCartMsg {
	
	    @Test
	    public void verifyCartEmptyMessage() throws Exception {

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

	        // Open Amazon
	        driver.get(prop.getProperty("url"));

	         VerifyEmptyCartMsgPage page = new VerifyEmptyCartMsgPage(driver);

	        // Search book
	        page.getSearchTF().sendKeys(prop.getProperty("bookName"));
	        page.getSearchBtn().click();

	        // Add book to cart
	        page.getAddToCartBtn().click();

	        // Increase quantity to 2
	        page.getIncreaseQtyBtn().click();

	        // Open cart
	        page.getCartIcon().click();

	        // Remove all items
	        page.getRemoveItemBtn().click();

	        // Verify empty cart message
	        Assert.assertTrue(
	                page.getEmptyCartMessage().isDisplayed(),
	                "Empty cart message not displayed"
	        );

	        System.out.println(page.getEmptyCartMessage().getText());

	        driver.quit();
	    }
	}



