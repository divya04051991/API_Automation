package PageRepository;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class IncreQtyBeyondAvailableStockPage {
	
	    WebDriver driver;

	    public IncreQtyBeyondAvailableStockPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(id = "twotabsearchtextbox")
	    private WebElement searchTF;

	    public WebElement getSearchTF() {
	        return searchTF;
	    }

	    @FindBy(xpath = "//input[@type='submit']")
	    private WebElement searchBtn;

	    public WebElement getSearchBtn() {
	        return searchBtn;
	    }

	    @FindBy(xpath = "(//button[@name='submit.addToCart'])[1]")
	    private WebElement addToCartBtn;

	    public WebElement getAddToCartBtn() {
	        return addToCartBtn;
	    }

	    @FindBy(xpath = "//span[@class='a-icon a-icon-small-add']")
	    private WebElement incrementQtyBtn;

	    public WebElement getIncrementQtyBtn() {
	        return incrementQtyBtn;
	    }

	    @FindBy(xpath = "//span[contains(text(),'limit')]")
	    private WebElement stockLimitMsg;

	    public WebElement getStockLimitMsg() {
	        return stockLimitMsg;
	    }

	   
	    public void searchBook(String bookName) {
	        searchTF.sendKeys(bookName);
	        searchBtn.click();
	    }

	    public void addBookToCart() {
	        addToCartBtn.click();
	    }

	    public void increaseQuantityBeyondLimit(int times) {
	        for (int i = 1; i <= times; i++) {
	            incrementQtyBtn.click();
	        }
	    }
	}



