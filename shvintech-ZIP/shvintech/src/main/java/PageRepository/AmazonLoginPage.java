package PageRepository;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class AmazonLoginPage {

	    WebDriver driver;

	    public AmazonLoginPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(id = "nav-link-accountList")
	    private WebElement signInLink;

	    public WebElement getSignInLink() {
	        return signInLink;
	    }

	    @FindBy(xpath = "//input[@name='email']")
	    private WebElement UsernameTF;

	    public WebElement getUsernameTF() {
	        return UsernameTF;
	    }

	    @FindBy(id = "continue")
	    private WebElement continueBtn;

	    public WebElement getContinueBtn() {
	        return continueBtn;
	    }

	    @FindBy(xpath = "//input[@name='password']")
	    private WebElement PasswordTF;

	    public WebElement getPasswordTF() {
	        return PasswordTF;
	    }

	    @FindBy(id = "signInSubmit")
	    private WebElement loginBtn;

	    public WebElement getLoginBtn() {
	        return loginBtn;
	    }

	   
	    public void clickSignIn() {
	        signInLink.click();
	    }

	    public void enterUsername(String username) {
	        UsernameTF.sendKeys(username);
	    }

	    public void clickContinue() {
	        continueBtn.click();
	    }

	    public void enterPassword(String password) {
	        PasswordTF.sendKeys(password);
	    }

	    public void clickLogin() {
	        loginBtn.click();
	    }
	}

