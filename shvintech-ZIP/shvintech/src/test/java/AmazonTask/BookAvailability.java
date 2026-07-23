package AmazonTask;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import PageRepository.BaseTestBookAvailability;
import PageRepository.BookAvailabilityPage;

public class BookAvailability extends BaseTestBookAvailability{

    @Test
    public void verifyBookAvailability() {

        BookAvailabilityPage page =new BookAvailabilityPage(driver);

        page.getSearchTextField()
                .sendKeys(prop.getProperty("searchBook"));

        page.getSearchButton().click();

        for (WebElement book : page.getAvailableBooks()) {
            System.out.println(book.getText());
        }
    }
}

