package PageRepository;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class BookAvailabilityPage {
	


	    WebDriver driver;

	    // Locators (POM STYLE YOU REQUESTED)

	    @FindBy(id = "twotabsearchtextbox")
	    private WebElement searchTextField;

	    @FindBy(xpath = "//input[@type='submit']")
	    private WebElement searchButton;

	    @FindBy(xpath = "//span[text()='Available instantly']")
	    private List<WebElement> availableBooks;

	    // Constructor
	    public BookAvailabilityPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Getter Methods (EXACT STYLE)

	    public WebElement getSearchTextField() {
	        return searchTextField;
	    }

	    public WebElement getSearchButton() {
	        return searchButton;
	    }

	    public List<WebElement> getAvailableBooks() {
	        return availableBooks;
	    }
	}

	


