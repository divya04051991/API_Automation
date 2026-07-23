package PageRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class VerifyCartPagePage {
	

	    WebDriver driver;

	    public VerifyCartPagePage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(xpath = "//input[@id='twotabsearchtextbox']")
	    private WebElement searchTF;

	    public WebElement getSearchTF() {
	        return searchTF;
	    }

	    @FindBy(xpath = "//input[@type='submit']")
	    private WebElement searchBtn;

	    public WebElement getSearchBtn() {
	        return searchBtn;
	    }

	    @FindBy(xpath = "(//button[text()='Add to cart'])[1]")
	    private WebElement addToCartBtn;

	    public WebElement getAddToCartBtn() {
	        return addToCartBtn;
	    }

	    @FindBy(xpath = "//span[contains(@class,'nav-cart-icon')]")
	    private WebElement cartIcon;

	    public WebElement getCartIcon() {
	        return cartIcon;
	    }

	    @FindBy(xpath = "//b[contains(text(),'FREE Delivery')]")
	    private WebElement freeDeliveryMsg;

	    public WebElement getFreeDeliveryMsg() {
	        return freeDeliveryMsg;
	    }
	}



