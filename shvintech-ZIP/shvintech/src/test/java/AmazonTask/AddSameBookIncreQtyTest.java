package AmazonTask;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PageRepository.FormDetailsIncreQty;

public class AddSameBookIncreQtyTest {

    WebDriver driver;
    Properties prop;
    FormDetailsIncreQty fm;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() throws IOException {

        FileInputStream fis =
                new FileInputStream("src/test/resources/AmazonData.Properties");

        prop = new Properties();
        prop.load(fis);

        driver = new ChromeDriver();
        driver.get(prop.getProperty("url"));
        driver.manage().window().maximize();

        // ✅ Explicit Wait initialization
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        fm = new FormDetailsIncreQty(driver);
    }

    @Test	
    public void verifyIncreaseQuantityOfSameBook() {

        // Wait until search box is visible
        wait.until(ExpectedConditions.visibilityOf(fm.getSearchTF()))
            .sendKeys(prop.getProperty("searchText"));

        // Wait until search icon is clickable
        wait.until(ExpectedConditions.elementToBeClickable(fm.getSearchIcon()))
            .click();

        //  Wait until Add to Cart button is clickable
        wait.until(ExpectedConditions.elementToBeClickable(fm.getAddToCart()))
            .click();

        //  Wait until quantity increase button is clickable
        wait.until(ExpectedConditions.elementToBeClickable(fm.getIncreaseQty()))
            .click();

        // Validate quantity value
        Assert.assertTrue(
            wait.until(ExpectedConditions.visibilityOf(fm.getQtyValue())).isDisplayed(),
            "Quantity value is not displayed" );

        System.out.println("Updated Quantity: " + fm.getQtyValue().getText());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
