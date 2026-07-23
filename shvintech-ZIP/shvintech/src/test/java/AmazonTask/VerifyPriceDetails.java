package AmazonTask;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PageRepository.VerifyPriceDetailsPage;


public class VerifyPriceDetails {

    WebDriver driver;
    VerifyPriceDetailsPage page;
    Properties prop;

    @BeforeMethod
    public void setup() throws Exception {

        prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/AmazonData.properties");
        prop.load(fis);

        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get(prop.getProperty("url"));

        page = new VerifyPriceDetailsPage(driver);
    }

    @Test
    public void verifyPriceDetails() {

        page.getSearchTF().sendKeys(prop.getProperty("searchBook"));
        page.getSearchBtn().click();

        Assert.assertTrue(page.getPriceList().size() > 0,
                "Price list is empty");

        for (WebElement price : page.getPriceList()) {
            System.out.println(price.getText());
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
