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

import PageRepository.VerifyQtyInCartPage;

public class VerifyQtyInCart {

    WebDriver driver;
    VerifyQtyInCartPage page;
    Properties prop;

    @BeforeMethod
    public void setup() throws Exception {

        prop = new Properties();
        FileInputStream fis =new FileInputStream("src/test/resources/AmazonData.properties");
        prop.load(fis);

        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get(prop.getProperty("url"));

        page = new VerifyQtyInCartPage(driver);
    }

    @Test
    public void verifyQuantityInCart() {

        page.getSearchTF().sendKeys(prop.getProperty("searchBook"));
        page.getSearchBtn().click();

        page.getAddToCartBtn().click();

        page.getIncreaseQtyBtn().click();
        page.getIncreaseQtyBtn().click();

        page.getCartLink().click();

        Assert.assertTrue(
                page.getSubtotalLabel().isDisplayed(),
                "Subtotal label is not displayed"
        );

        System.out.println(page.getSubtotalLabel().getText());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
