package AmazonTask;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import PageRepository.FormDetails;
import PageRepository.SignInPage;

public class AddBookToCartAfterLogin {
	 @Test
	    public void fillFormTest() throws Exception {

	        WebDriver driver = new ChromeDriver();
	        driver.get("https://www.amazon.in/");
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	        Properties p = new Properties();
	        InputStream is = getClass()
	                .getClassLoader()
	                .getResourceAsStream("AmazonData.properties");
	        p.load(is);

	        SignInPage sip=new SignInPage(driver);
	      

	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        
	        js.executeScript("arguments[0].click();",sip.getSignIn());
	        
	        sip.getMobileNo().sendKeys(p.getProperty("MobileNo"));
	        
	        js.executeScript("arguments[0].click();",sip.getContinueBtn());
	        
	        sip.getPasswordTF().sendKeys(p.getProperty("PasswordTF"));
	
	        js.executeScript("arguments[0].click();",sip.getFinalSignIn());
    	
	        FormDetails fds=new FormDetails(driver);
	        fds.getSearchTF().sendKeys(p.getProperty("SearchTF"));
	        
	        js.executeScript("arguments[0].click();",fds.getSearchIcon());
	        
		    js.executeScript("arguments[0].click();",fds.getAddToCart());
	 }
}

