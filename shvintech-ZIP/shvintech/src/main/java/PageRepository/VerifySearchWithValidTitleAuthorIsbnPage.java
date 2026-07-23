package PageRepository;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class VerifySearchWithValidTitleAuthorIsbnPage {

	    WebDriver driver;

	    public VerifySearchWithValidTitleAuthorIsbnPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Search text field
	    @FindBy(xpath = "//input[@id='twotabsearchtextbox']")
	    private WebElement searchTF;

	    public WebElement getSearchTF() {
	        return searchTF;
	    }

	    // Search button
	    @FindBy(xpath = "//input[@type='submit']")
	    private WebElement searchBtn;

	    public WebElement getSearchBtn() {
	        return searchBtn;
	    }

	    // Search result book titles
	    @FindBy(xpath = "//span[@class='a-size-medium a-color-base a-text-normal']")
	    private List<WebElement> searchResults;

	    public List<WebElement> getSearchResults() {
	        return searchResults;
	    }
	}



