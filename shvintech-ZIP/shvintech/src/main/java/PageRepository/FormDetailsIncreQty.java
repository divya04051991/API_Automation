package PageRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FormDetailsIncreQty {
	
	    WebDriver driver;
	    WebDriverWait wait;

	    // ======== Locators ========

	    @FindBy(id = "twotabsearchtextbox")
	    private WebElement SearchTF;

	    @FindBy(xpath = "//input[@type='submit']")
	    private WebElement SearchIcon;

	    @FindBy(xpath = "(//button[@name='submit.addToCart'])[1]")
	    private WebElement AddToCart;

	    @FindBy(xpath = "//span[@data-a-selector='increment-icon']")
	    private WebElement IncreaseQty;

	    @FindBy(xpath = "(//span[@data-a-selector='value'])[2]")
	    private WebElement QtyValue;

	    // ======== Constructor ========
	    public FormDetailsIncreQty(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	        PageFactory.initElements(driver, this);
	    }

	    // ======== Getter / Action Methods ========

	    public WebElement getSearchTF() {
	        wait.until(ExpectedConditions.visibilityOf(SearchTF));
	        return SearchTF;
	    }

	    public WebElement getSearchIcon() {
	        wait.until(ExpectedConditions.elementToBeClickable(SearchIcon));
	        return SearchIcon;
	    }

	    public WebElement getAddToCart() {
	        wait.until(ExpectedConditions.elementToBeClickable(AddToCart));
	        return AddToCart;
	    }

	    public WebElement getIncreaseQty() {
	        wait.until(ExpectedConditions.elementToBeClickable(IncreaseQty));
	        return IncreaseQty;
	    }

	    public WebElement getQtyValue() {
	        wait.until(ExpectedConditions.visibilityOf(QtyValue));
	        return QtyValue;
	    }
	}


