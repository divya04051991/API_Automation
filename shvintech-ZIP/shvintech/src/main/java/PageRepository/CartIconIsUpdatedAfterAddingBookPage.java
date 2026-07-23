package PageRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartIconIsUpdatedAfterAddingBookPage {
	
	    WebDriver driver;

	    public CartIconIsUpdatedAfterAddingBookPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Login email field
	    @FindBy(id = "ap_email")
	    private WebElement emailTF;
	    public WebElement getEmailTF() { return emailTF; }

	    // Login continue button
	    @FindBy(id = "continue")
	    private WebElement continueBtn;
	    public WebElement getContinueBtn() { return continueBtn; }

	    // Password field
	    @FindBy(xpath = "//input[@name='password']")
	    private WebElement passwordTF;
	    public WebElement getPasswordTF() { return passwordTF; }

	    // Sign-in button
	    @FindBy(id = "signInSubmit")
	    private WebElement signInBtn;
	    public WebElement getSignInBtn() { return signInBtn; }

	    // Search box
	    @FindBy(id = "twotabsearchtextbox")
	    private WebElement searchTF;
	    public WebElement getSearchTF() { return searchTF; }

	    // Search button
	    @FindBy(id = "nav-search-submit-button")
	    private WebElement searchBtn;
	    public WebElement getSearchBtn() { return searchBtn; }

	    // Add first book to cart
	    @FindBy(xpath = "(//input[@name='submit.add-to-cart'])[1]")
	    private WebElement addToCartBtn;
	    public WebElement getAddToCartBtn() { return addToCartBtn; }

	    // Cart count icon
	    @FindBy(id = "nav-cart-count")
	    private WebElement cartCount;
	    public WebElement getCartCount() { return cartCount; }
	}



