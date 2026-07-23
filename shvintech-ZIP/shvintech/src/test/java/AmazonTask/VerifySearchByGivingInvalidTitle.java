package AmazonTask;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PageRepository.VerifySearchByGivingInvalidTitlePage;


public class VerifySearchByGivingInvalidTitle {

	    WebDriver driver;
	    VerifySearchByGivingInvalidTitlePage page;
	    Properties prop;

	    @BeforeMethod
	    public void setup() throws Exception {

	        prop = new Properties();
	        FileInputStream fis =new FileInputStream("src/test/resources/AmazonData.properties");
	        prop.load(fis);

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        driver.get(prop.getProperty("url"));

	        page = new VerifySearchByGivingInvalidTitlePage(driver);
	    }

	    @Test
	    public void verifySearchWithInvalidTitle() {

	        page.getSearchTF().sendKeys(prop.getProperty("invalidSearchText"));
	        page.getSearchBtn().click();

	        Assert.assertTrue(
	                page.getNoResultMsg().isDisplayed(),
	                "No result message is not displayed");

	        System.out.println(page.getNoResultMsg().getText());
	    }

	    @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }
	}
