package AmazonTask;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageRepository.CartPersistanceAfterRefreshPage;
public class CartPersistanceAfterRefresh {

	    WebDriver driver;
	    CartPersistanceAfterRefreshPage amazon;
	    Properties prop;

	    @BeforeClass
	    public void setup() throws Exception {

	        prop = new Properties();
	        FileInputStream fis = new FileInputStream("src/test/resources/AmazonData.properties");
	        prop.load(fis);
            
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	        driver.get(prop.getProperty("url"));

	        amazon = new CartPersistanceAfterRefreshPage(driver);
	    }

	    @Test
	    public void verifyCartPersistenceAfterRefresh() throws InterruptedException {

	        // Login
	        amazon.getEmailTF().sendKeys(prop.getProperty("email"));
	        amazon.getContinueBtn().click();
	        amazon.getPasswordTF().sendKeys(prop.getProperty("password"));
	        amazon.getSignInBtn().click();

	        amazon.getSearchTF().sendKeys(prop.getProperty("bookname"));
	        amazon.getSearchBtn().click();

	        // Add Book to Cart
	        amazon.getAddToCartBtn().click();
	        Thread.sleep(3000);

	        // Refresh Page
	        driver.navigate().refresh();

	        // Navigate to Cart
	        amazon.getCartIcon().click();

	        // Cart retains item
	        Assert.assertTrue(
	                amazon.getCartItem().isDisplayed(),
	                "Cart does not retain previously added items after refresh"
	        );
	    }

	    @AfterClass
	    public void tearDown() {
	        driver.quit();
	    }
	}