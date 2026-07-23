package PageRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class VerifySearchByGivingInvalidTitlePage {
	
	    WebDriver driver;

	    public VerifySearchByGivingInvalidTitlePage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(xpath = "//input[@type='text']")
	    private WebElement searchTF;

	    public WebElement getSearchTF() {
	        return searchTF;
	    }

	    @FindBy(xpath = "//input[@type='submit']")
	    private WebElement searchBtn;

	    public WebElement getSearchBtn() {
	        return searchBtn;
	    }

	    @FindBy(xpath = "//span[contains(text(),'No results')]")
	    private WebElement noResultMsg;

	    public WebElement getNoResultMsg() {
	        return noResultMsg;
	    }
	}



