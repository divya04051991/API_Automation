package PageRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class IncreaseQtyFromCartPage {
	
	    WebDriver driver;

	    public IncreaseQtyFromCartPage(WebDriver driver) {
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

	    // Add to cart (first product)
	    @FindBy(xpath = "(//button[@name='submit.addToCart'])[1]")
	    private WebElement addToCartBtn;

	    public WebElement getAddToCartBtn() {
	        return addToCartBtn;
	    }

	    // Cart icon
	    @FindBy(xpath = "//a[@id='nav-cart']")
	    private WebElement cartIcon;

	    public WebElement getCartIcon() {
	        return cartIcon;
	    }

	    // Increase quantity button
	    @FindBy(xpath = "//span[@class='a-icon a-icon-small-add']")
	    private WebElement increaseQtyBtn;

	    public WebElement getIncreaseQtyBtn() {
	        return increaseQtyBtn;
	    }

	    // Quantity label
	    @FindBy(xpath = "//span[@id='sc-subtotal-label-buybox']")
	    private WebElement qtyLabel;

	    public WebElement getQtyLabel() {
	        return qtyLabel;
	    }
	}


