package PageRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddSameBookToCartToIncQtyPage {
	

	
	    WebDriver driver;

	    public AddSameBookToCartToIncQtyPage(WebDriver driver) {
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

	    // Add to cart button
	    @FindBy(xpath = "(//button[@name='submit.addToCart'])[1]")
	    private WebElement addToCartBtn;

	    public WebElement getAddToCartBtn() 
	    {
	        return addToCartBtn;
	    }
        //
	    @FindBy(xpath = "(//button[@class='a-declarative'])[4]")
	    private WebElement ClickIncrBtn;
	    
	    public WebElement getClickIncrBtn()
	    {
			return ClickIncrBtn;
	    	
	    }
	    // Cart icon
	    @FindBy(xpath = "//a[@id='nav-cart']")
	    private WebElement cartIcon;

	    public WebElement getCartIcon() {
	        return cartIcon;
	    }

	    // Quantity text in cart
	    @FindBy(xpath = "//span[@class='a-dropdown-prompt']")
	    private WebElement quantityText;

	    public WebElement getQuantityText() {
	        return quantityText;
	    }
	}



