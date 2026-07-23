package PageRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RemoveLastBookFromCartPage {
	
	    WebDriver driver;

	    // Locators

	    @FindBy(id = "twotabsearchtextbox")
	    private WebElement searchTF;

	    @FindBy(xpath = "//input[@type='submit']")
	    private WebElement searchBtn;

	    @FindBy(xpath = "(//button[@name='submit.addToCart'])[1]")
	    private WebElement addToCartBtn;

	    @FindBy(id = "nav-cart")
	    private WebElement cartBtn;

	    @FindBy(xpath = "//span[@class='a-icon a-icon-small-trash']")
	    private WebElement removeBtn;

	    @FindBy(xpath = "//h3[contains(text(),'Your Amazon Cart is empty')]")
	    private WebElement emptyCartMsg;

	    // Constructor
	    public RemoveLastBookFromCartPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Getter Methods (EXACT FORMAT)

	    public WebElement getSearchTF() {
	        return searchTF;
	    }

	    public WebElement getSearchBtn() {
	        return searchBtn;
	    }

	    public WebElement getAddToCartBtn() {
	        return addToCartBtn;
	    }

	    public WebElement getCartBtn() {
	        return cartBtn;
	    }

	    public WebElement getRemoveBtn() {
	        return removeBtn;
	    }

	    public WebElement getEmptyCartMsg() {
	        return emptyCartMsg;
	    }
	}

