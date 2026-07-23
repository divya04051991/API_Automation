package PageRepository;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCartBtnVisbilityInStockPage {

	
	    WebDriver driver;

	    public AddToCartBtnVisbilityInStockPage(WebDriver driver) {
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

	    // In Stock text
	    @FindBy(xpath = "//span[contains(text(),'In stock')]")
	    private List<WebElement> inStockLabels;

	    public List<WebElement> getInStockLabels() {
	        return inStockLabels;
	    }

	    // Add to Cart buttons
	    @FindBy(xpath = "//button[@name='submit.addToCart']")
	    private List<WebElement> addToCartButtons;

	    public List<WebElement> getAddToCartButtons() {
	        return addToCartButtons;
	    }
	}


