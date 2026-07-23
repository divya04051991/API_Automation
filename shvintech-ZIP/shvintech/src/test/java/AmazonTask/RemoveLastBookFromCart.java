package AmazonTask;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PageRepository.RemoveLastBookFromCartPage;
public class RemoveLastBookFromCart {

    WebDriver driver;
    Properties prop;
    RemoveLastBookFromCartPage page;

    @BeforeMethod
    public void setup() throws Exception {

        prop = new Properties();
        FileInputStream fis =new FileInputStream("src/test/resources/AmazonData.properties");
        prop.load(fis);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get(prop.getProperty("url"));

        page = new RemoveLastBookFromCartPage(driver);
    }

    @Test
    public void verifyRemoveLastBookFromCart() {

        page.getSearchTF().sendKeys(prop.getProperty("searchBook"));
        page.getSearchBtn().click();

        page.getAddToCartBtn().click();
        page.getCartBtn().click();

        page.getRemoveBtn().click();
        page.getCartBtn().click();

        if (page.getEmptyCartMsg().isDisplayed()) {
            System.out.println(page.getEmptyCartMsg().getText());
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
