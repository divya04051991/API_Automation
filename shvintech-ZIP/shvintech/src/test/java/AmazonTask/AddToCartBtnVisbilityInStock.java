package AmazonTask;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageRepository.AddToCartBtnVisbilityInStockPage;

public class AddToCartBtnVisbilityInStock {
	

	    @Test
	    public void verifyAddToCartButtonForInStockBooks() throws Exception {

	        
	        Properties prop = new Properties();
	        InputStream is = getClass()
	                .getClassLoader()
	                .getResourceAsStream("AmazonData.properties");
	        prop.load(is);

	     
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	 
	        driver.get(prop.getProperty("url"));

	        AddToCartBtnVisbilityInStockPage page = new AddToCartBtnVisbilityInStockPage(driver);

	       
	        page.getSearchTF().sendKeys(prop.getProperty("searchText"));
	        page.getSearchBtn().click();

	        //Add to Cart visible & enabled for In Stock books
	        int inStockCount = page.getInStockLabels().size();
	        int addToCartCount = page.getAddToCartButtons().size();

	        Assert.assertTrue(inStockCount > 0,
	                "No In Stock books found");

	        Assert.assertTrue(addToCartCount >= inStockCount,"Add to Cart button not available for all In Stock books");

	        System.out.println("In Stock books count: " + inStockCount);
	        System.out.println("Add to Cart buttons count: " + addToCartCount);

	        driver.quit();
	    }
}