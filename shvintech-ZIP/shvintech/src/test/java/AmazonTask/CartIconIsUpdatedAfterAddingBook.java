package AmazonTask;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageRepository.CartIconIsUpdatedAfterAddingBookPage;

public class CartIconIsUpdatedAfterAddingBook {

	    WebDriver driver;
	    CartIconIsUpdatedAfterAddingBookPage amazon;
	    Properties prop;

	    @BeforeClass
	    public void setup() throws IOException {
	       
	        prop = new Properties();
	        FileInputStream fis = new FileInputStream("src/test/resources/AmazonData.properties");
	        prop.load(fis);
	        
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	    
	        driver.get(prop.getProperty("url"));

	        amazon = new CartIconIsUpdatedAfterAddingBookPage(driver);
	    }

	    @Test
	    public void verifyCartIconUpdates() throws InterruptedException {
	       
	        amazon.getEmailTF().sendKeys(prop.getProperty("username"));
	        amazon.getContinueBtn().click();
	        amazon.getPasswordTF().sendKeys(prop.getProperty("password"));
	        amazon.getSignInBtn().click();

	        // Search book
	        amazon.getSearchTF().sendKeys(prop.getProperty("searchBook"));
	        amazon.getSearchBtn().click();

	        // Get initial cart count
	        int initialCartCount = Integer.parseInt(amazon.getCartCount().getText());

	        // Add book to cart
	        amazon.getAddToCartBtn().click();

	        // Wait for cart count to update
	        Thread.sleep(3000);

	        // Get updated cart count
	        int updatedCartCount = Integer.parseInt(amazon.getCartCount().getText());

	        // Verify cart count increments
	        Assert.assertEquals(updatedCartCount, initialCartCount + 1, "Cart icon count did not increment correctly!");
	    }

	    @AfterClass
	    public void teardown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}



