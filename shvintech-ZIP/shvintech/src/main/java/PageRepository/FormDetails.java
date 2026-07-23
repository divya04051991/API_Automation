package PageRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FormDetails {

	 WebDriver driver;
	 
	 @FindBy(xpath="//input[@type='text']")
	 private WebElement SearchTF;
	 
	 @FindBy(xpath="//input[@type='submit']")
	 private WebElement SearchIcon;
	 
	 @FindBy(xpath="(//button[@aria-label='Add to cart'])[1]")
	 private WebElement AddToCart;

	 public FormDetails(WebDriver driver) 
	    {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }



      public WebElement getSearchTF()
      {
		return SearchTF;
    	  
      }
      public WebElement getSearchIcon()
      {
		return SearchIcon;
    	  
      }
      public WebElement getAddToCart()
      {
    	  return AddToCart;
      }



	 






}


