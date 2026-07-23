package PageRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchWithValidTitleAndIsbnPage {
	
	    WebDriver driver;

	    public SearchWithValidTitleAndIsbnPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Search text field
	    @FindBy(xpath = "//input[@type='text']")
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

	    // Book image
	    @FindBy(xpath = "(//img[@alt='ATOMIC HABITS'])[1]")
	    private WebElement bookImg;

	    public WebElement getBookImg() {
	        return bookImg;
	    }

	    // See all formats
	    @FindBy(xpath = "//span[text()='See all formats and editions']")
	    private WebElement formatsLink;

	    public WebElement getFormatsLink() {
	        return formatsLink;
	    }

	    // Format details
	    @FindBy(xpath = "(//div[contains(@class,'_bW9yc_item')])[1]")
	    private WebElement formatDetails;

	    public WebElement getFormatDetails() {
	        return formatDetails;
	    }
	}



