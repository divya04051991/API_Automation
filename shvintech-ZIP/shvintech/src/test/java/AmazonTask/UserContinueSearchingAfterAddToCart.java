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

import PageRepository.UserContinueSearchingAfterAddToCartPage;

public class UserContinueSearchingAfterAddToCart {
	
	    WebDriver driver;
	    UserContinueSearchingAfterAddToCartPage amazon;
	    Properties prop;

	    @BeforeClass
	    public void setup() throws Exception {

	        prop = new Properties();
	        FileInputStream fis = new FileInputStream("src/test/resources/AmazonData.properties");
	        prop.load(fis);

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	       driver.get("https://www.amazon.in/");

	        amazon = new UserContinueSearchingAfterAddToCartPage(driver);
	    }

	    @Test
	    public void verifyUserCanContinueSearchingAfterAddingToCart() throws InterruptedException {

	        amazon.getEmailTF().sendKeys(prop.getProperty("email"));
	        amazon.getContinueBtn().click();
	        amazon.getPasswordTF().sendKeys(prop.getProperty("password"));
	        amazon.getSignInBtn().click();

	        // First Search
	        amazon.getSearchTF().sendKeys(prop.getProperty("firstBook"));
	        amazon.getSearchBtn().click();

	        // Add Book to Cart
	        amazon.getAddToCartBtn().click();
	        Thread.sleep(3000);

	        // Navigate back to search page
	        driver.navigate().back();

	        //another search
	        amazon.getSearchTF().clear();
	        amazon.getSearchTF().sendKeys(prop.getProperty("secondBook"));
	        amazon.getSearchBtn().click();

	        // Search works normally
	        Assert.assertTrue(
	                driver.getTitle().toLowerCase().contains("amazon"),
	                "Search functionality not working after adding product to cart");
	    }

	    @AfterClass
	    public void tearDown() 
	    {
	        driver.quit();
	    }
	}



