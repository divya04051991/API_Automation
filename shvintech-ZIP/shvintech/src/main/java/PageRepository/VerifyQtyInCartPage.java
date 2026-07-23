package PageRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VerifyQtyInCartPage {

	    WebDriver driver;

	    public VerifyQtyInCartPage(WebDriver driver) 
	    {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(xpath = "//input[@id='twotabsearchtextbox']")
	    private WebElement searchTF;

	    public WebElement getSearchTF() 
	    {
	        return searchTF;
	    }

	    @FindBy(xpath = "//input[@type='submit']")
	    private WebElement searchBtn;

	    public WebElement getSearchBtn() 
	    {
	        return searchBtn;
	    }

	    @FindBy(xpath = "(//button[@name='submit.addToCart'])[1]")
	    private WebElement addToCartBtn;

	    public WebElement getAddToCartBtn() 
	    {
	        return addToCartBtn;
	    }

	    @FindBy(xpath = "//span[contains(@class,'a-icon-small-add')]")
	    private WebElement increaseQtyBtn;

	    public WebElement getIncreaseQtyBtn() 
	    {
	        return increaseQtyBtn;
	    }

	    @FindBy(xpath = "//a[@id='nav-cart']")
	    private WebElement cartLink;

	    public WebElement getCartLink() 
	    {
	        return cartLink;
	    }

	    @FindBy(xpath = "//span[@id='sc-subtotal-label-buybox']")
	    private WebElement subtotalLabel;

	    public WebElement getSubtotalLabel() 
	    {
	        return subtotalLabel;
	    }
	}



