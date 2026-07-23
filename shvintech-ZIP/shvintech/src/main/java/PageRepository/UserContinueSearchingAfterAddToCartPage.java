package PageRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserContinueSearchingAfterAddToCartPage {
	
	
	    WebDriver driver;

	    public UserContinueSearchingAfterAddToCartPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Email Text Field
	    @FindBy(id = "ap_email")
	    private WebElement EmailTF;
	    
	    public WebElement getEmailTF() {
	        return EmailTF;
	    }

	    // Continue Button
	    @FindBy(id = "continue")
	    private WebElement ContinueBtn;
	    
	    public WebElement getContinueBtn() {
	        return ContinueBtn;
	    }

	    // Password Text Field (AS REQUESTED)
	    @FindBy(xpath = "//input[@name='password']")
	    private WebElement PasswordTF;
	    
	    public WebElement getPasswordTF() {
	        return PasswordTF;
	    }

	    // Sign In Button
	    @FindBy(id = "signInSubmit")
	    private WebElement SignInBtn;
	    
	    public WebElement getSignInBtn() {
	        return SignInBtn;
	    }

	    // Search Text Field
	    @FindBy(id = "twotabsearchtextbox")
	    private WebElement SearchTF;
	    
	    public WebElement getSearchTF() {
	        return SearchTF;
	    }

	    // Search Button
	    @FindBy(id = "nav-search-submit-button")
	    private WebElement SearchBtn;
	    
	    public WebElement getSearchBtn() {
	        return SearchBtn;
	    }

	    // Add to Cart Button (first product)
	    @FindBy(xpath = "(//input[@name='submit.add-to-cart'])[1]")
	    private WebElement AddToCartBtn;
	    
	    public WebElement getAddToCartBtn() {
	        return AddToCartBtn;
	    }
	}



