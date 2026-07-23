package AmazonTask;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PageRepository.SearchWithValidTitleAndIsbnPage;

public class SearchWithValidTitleAndIsbn {

    WebDriver driver;
    SearchWithValidTitleAndIsbnPage page;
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

        page = new SearchWithValidTitleAndIsbnPage(driver);
    }

    @Test
    public void verifySearchWithValidTitleAndIsbn() {

        page.getSearchTF().sendKeys(prop.getProperty("searchingText"));
        page.getSearchBtn().click();

        page.getBookImg().click();
        page.getFormatsLink().click();

        Assert.assertTrue(
                page.getFormatDetails().isDisplayed(),
                "Format details are not displayed"
        );

        System.out.println(page.getFormatDetails().getText());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
