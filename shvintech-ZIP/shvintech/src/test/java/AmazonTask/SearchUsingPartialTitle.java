package AmazonTask;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import PageRepository.SearchUsingPartialTitlePage;


public class SearchUsingPartialTitle {

	@Test
	    public void verifySearchUsingPartialTitle() throws Exception {

	        // Load properties
	        Properties prop = new Properties();
	        InputStream is = getClass()
	                .getClassLoader()
	                .getResourceAsStream("AmazonData.properties");
	        prop.load(is);

	 
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        driver.get(prop.getProperty("url"));

	        SearchUsingPartialTitlePage searchPage = new SearchUsingPartialTitlePage(driver);

	        //Verify search bar is visible
	        Assert.assertTrue(searchPage.getSearchTF().isDisplayed(),
	                "Search box is not displayed");

	        // Search using partial title
	        searchPage.searchUsingPartialTitle(prop.getProperty("partialTitle"));

	        //Validation
	        Assert.assertTrue(searchPage.getSearchResults().size() > 0,
	                "No books displayed for partial title search");

	        // Print result
	        for (WebElement e : searchPage.getSearchResults())
	        {
	            System.out.println(e.getText());
	        }

	        driver.quit();
	    }
	}


	