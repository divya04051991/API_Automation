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

import PageRepository.IncreQtyBeyondAvailableStockPage;


public class IncreQtyBeyondAvailableStock {

	    WebDriver driver;
	    Properties prop;

	    @BeforeMethod
	    public void setup() throws Exception {

	        prop = new Properties();
	        FileInputStream fis =
	                new FileInputStream("src/test/resources/AmazonData.properties");
	        prop.load(fis);

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        driver.get(prop.getProperty("url"));
	    }

	    @Test
	    public void verifyIncreaseQtyBeyondAvailableStock() {

	    	IncreQtyBeyondAvailableStockPage  cartPage = new IncreQtyBeyondAvailableStockPage (driver);

	        // Search book
	        cartPage.searchBook(prop.getProperty("searchBook"));

	        // Add book to cart
	        cartPage.addBookToCart();

	        // Increase quantity beyond stock limit
	        cartPage.increaseQuantityBeyondLimit(10);

	        // Validation
	        Assert.assertTrue(cartPage.getStockLimitMsg().isDisplayed(),
	                "Quantity restriction message is not displayed");

	        System.out.println(cartPage.getStockLimitMsg().getText());
	    }

	    @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }
	
}
