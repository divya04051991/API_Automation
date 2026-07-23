package PageRepository;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTestBookAvailability {
	
 protected WebDriver driver;
	    protected Properties prop;

	    @BeforeMethod
	    public void setup() {
	        try {
	            prop = new Properties();
	            FileInputStream fis =
	                    new FileInputStream("src/test/resources/AmazonData.properties");
	            prop.load(fis);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        driver.manage().window().maximize();
	        driver.get(prop.getProperty("url"));
	    }

	    @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }
	}

	


