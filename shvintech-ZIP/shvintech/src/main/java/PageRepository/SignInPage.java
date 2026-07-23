package PageRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignInPage {
	 WebDriver driver;
	 
	 @FindBy(xpath="//span[text()='Hello, sign in']")
	 private WebElement SignIn;
	 
	 @FindBy(xpath="//input[@type='email']")
	 private WebElement MobileNo;
	 
	 @FindBy(xpath="//span[@id='continue']")
	 private WebElement ContinueBtn;
	 
	 @FindBy(xpath="//input[@name='password']")
	 private WebElement PasswordTF;
	 
	 @FindBy(xpath="//span[@id='auth-signin-button']")
	 private WebElement FinalSignIn;
	 
	 
	 
	 

	 public  SignInPage(WebDriver driver) 
	    {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	 public WebElement getSignIn()
	 {
		return SignIn;
		 
	 }
	
	 public WebElement getMobileNo() 
	 {
		
		return MobileNo;
	 }
	
	 public WebElement getContinueBtn() 
	 {
		return ContinueBtn;
	 }
	 public WebElement getPasswordTF()
	 {
		return PasswordTF;
		 
	 }
	 public WebElement getFinalSignIn()
	 {
		return FinalSignIn;
		 
	 }


}
