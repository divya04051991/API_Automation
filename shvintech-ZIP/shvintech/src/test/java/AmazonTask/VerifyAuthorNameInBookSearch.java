package AmazonTask;
import java.time.Duration;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PageRepository.VerifyAuthorNameInBookSearchPage;


public class VerifyAuthorNameInBookSearch {

    WebDriver driver;
    VerifyAuthorNameInBookSearchPage page;
    Properties prop;

    @BeforeMethod
    public void setup() throws Exception {

        prop = new Properties();
        FileInputStream fis =
                new FileInputStream("src/test/resources/AmazonData.properties");
        prop.load(fis);

        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get(prop.getProperty("url"));

        page = new VerifyAuthorNameInBookSearchPage(driver);
    }

    @Test
    public void verifyAuthorNameInBookSearch() {

        page.getSearchTF().sendKeys(prop.getProperty("searchBook"));
        page.getSearchBtn().click();

        String actualAuthor = page.getAuthorName().getText();
        String expectedAuthor = prop.getProperty("authorName");

        System.out.println("Author Name: " + actualAuthor);

        Assert.assertEquals(actualAuthor, expectedAuthor,
                "Author name does not match");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
