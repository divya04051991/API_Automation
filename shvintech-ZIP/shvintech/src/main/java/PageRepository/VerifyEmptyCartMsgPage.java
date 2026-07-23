package PageRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class VerifyEmptyCartMsgPage {

	    WebDriver driver;

	    public VerifyEmptyCartMsgPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Search box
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

	    // Add to cart button
	    @FindBy(xpath = "(//button[@name='submit.addToCart'])[1]")
	    private WebElement addToCartBtn;

	    public WebElement getAddToCartBtn() {
	        return addToCartBtn;
	    }

	    // Increase quantity (+)
	    @FindBy(xpath = "//span[@class='a-icon a-icon-small-add']")
	    private WebElement increaseQtyBtn;

	    public WebElement getIncreaseQtyBtn() {
	        return increaseQtyBtn;
	    }

	    // Cart icon
	    @FindBy(xpath = "//a[@id='nav-cart']")
	    private WebElement cartIcon;

	    public WebElement getCartIcon() {
	        return cartIcon;
	    }

	    // Remove item (trash icon)
	    @FindBy(xpath = "//span[contains(@class,'a-icon-small-trash')]")
	    private WebElement removeItemBtn;

	    public WebElement getRemoveItemBtn() {
	        return removeItemBtn;
	    }

	    // Empty cart message
	    @FindBy(xpath = "//h3[contains(text(),'Your Amazon Cart is empty')]")
	    private WebElement emptyCartMessage;

	    public WebElement getEmptyCartMessage() {
	        return emptyCartMessage;
	    }
	}



