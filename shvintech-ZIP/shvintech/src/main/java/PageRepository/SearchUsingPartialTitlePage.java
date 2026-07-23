package PageRepository;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class SearchUsingPartialTitlePage {
	
	

	    WebDriver driver;

	    public SearchUsingPartialTitlePage(WebDriver driver) 
	    {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(id = "twotabsearchtextbox")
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

	    @FindBy(xpath = "//span[@class='a-size-medium a-color-base a-text-normal']")
	    private List<WebElement> searchResults;

	    public List<WebElement> getSearchResults() 
	    {
	        return searchResults;
	    }

	    
	    public void searchUsingPartialTitle(String title) 
	    {
	        searchTF.sendKeys(title);
	        searchBtn.click();
	    }
	}



