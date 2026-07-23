package AmazonTask;

import org.testng.annotations.Test;

import PageRepository.AmazonLoginPage;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PageRepository.AmazonLoginPage;

public class AmazonLogin{

    WebDriver driver;
    Properties prop;

    @BeforeMethod
    public void setup() throws Exception {

        prop = new Properties();
        FileInputStream fis =
                new FileInputStream("src/test/resources/AmazonData.properties");
        prop.load(fis);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get(prop.getProperty("url"));
    }

    @Test
    public void verifyAmazonLogin() {

        AmazonLoginPage loginPage = new AmazonLoginPage(driver);

        loginPage.clickSignIn();
        loginPage.enterUsername(prop.getProperty("username"));
        loginPage.clickContinue();
        loginPage.enterPassword(prop.getProperty("password"));
        loginPage.clickLogin();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
