package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class Loginpage {
	 public  WebDriver driver;
	 public Loginpage(WebDriver driver)
		{
		 this.driver=driver;	
			PageFactory.initElements(driver, this);
		}
	 
	 @FindBy(xpath =  "//a[@class='ico-login']")
	 public WebElement Loginlink;
	 
	 public void clickNavlogin()
	 {
	 Loginlink.click();
	 }
	 
	 @FindBy(name = "Email")
	 public WebElement seteMail;
	 
	 public void SetEmail(String Email)
	 {
		seteMail.sendKeys(Email); 
	 } 
	 @FindBy(name = "Password")
	 public WebElement setPassword;
	 
	 public void SetPassword(String Pswd)
	 {
		 setPassword.sendKeys(Pswd);
	 }	 
	 @FindBy(xpath = "//label[@for='RememberMe']")
	 public WebElement remembermeCHCK;
	 
	 public void ClickrememberCHCK()
	 {
	  remembermeCHCK.click();
	 }
	 
	 public boolean isClickrememberVisible() {
		 return remembermeCHCK.isDisplayed();
	 }
	 
	 @FindBy(xpath = "//a[normalize-space()='Forgot password?']")
	 public WebElement forgetLnk;
	 
	 public boolean isClickForgetlnkVisible()
	 {
		return forgetLnk.isDisplayed();
	 }
	 
	 @FindBy(xpath  = "//input[@value='Log in']")
	 public WebElement clickloginBtn;
	 
	 public void ClickloginBtn()
	 {
		 clickloginBtn.click();
	 }
	 
	 @FindBy(xpath = "//li[normalize-space()='No customer account found']")
	 public WebElement errorMsgforclicklogin;
	 
	 public String Geterrormsg() {
		 return errorMsgforclicklogin.getText();
	 }
	 
	 
	 public void login(String email, String pass) {
		 SetEmail(email);
		 SetPassword(pass);
		 ClickloginBtn(); 
	 }
	
	 }
