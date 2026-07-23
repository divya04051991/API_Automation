package AmazonTask;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageRepository.VerifySearchWithValidTitleAuthorIsbnPage;

public class VerifySearchWithValidTitleAuthorIsbn {

    @Test
    public void verifySearchWithTitleAuthorISBN() throws Exception {

        // Load properties file
        Properties prop = new Properties();
        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("AmazonData.properties");
        prop.load(is);

       
        System.setProperty("webdriver.chrome.driver","C:\\WebDrivers\\chromedriver.exe");

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        // Open Amazon
        driver.get(prop.getProperty("url"));

        VerifySearchWithValidTitleAuthorIsbnPage searchPage =
                new VerifySearchWithValidTitleAuthorIsbnPage(driver);

        // Enter title + author + ISBN
        searchPage.getSearchTF().sendKeys(prop.getProperty("searchData"));
        searchPage.getSearchBtn().click();

        // Verification: matching books displayed
        Assert.assertTrue(
                searchPage.getSearchResults().size() > 0,
                "No matching books displayed"
        );

        // Print book titles
        for (WebElement book : searchPage.getSearchResults()) {
            System.out.println(book.getText());
        }

        driver.quit();
    }
}
