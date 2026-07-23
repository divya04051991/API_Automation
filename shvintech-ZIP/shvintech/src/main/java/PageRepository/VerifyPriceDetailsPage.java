package PageRepository;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class VerifyPriceDetailsPage {

	    WebDriver driver;

	    public VerifyPriceDetailsPage(WebDriver driver) {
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

	    @FindBy(xpath = "//span[@class='a-price-whole']")
	    private List<WebElement> priceList;

	    public List<WebElement> getPriceList() {
	        return priceList;
	    }
	}


