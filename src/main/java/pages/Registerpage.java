package pages;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registerpage {
	 public  WebDriver driver;
     /*public void test() {
 	 
 	WebElement  navRegister=driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[1]/a"));
 	  driver.findElement(By.id("gender-male"));
 	  driver.findElement(By.id("FirstName")).sendKeys("Rahul");
 	  driver.findElement(By.id("LastName")).sendKeys("Shetty");
 	  driver.findElement(By.name("Email"));
 	  driver.findElement(By.name("Password"));
 	  driver.findElement(By.name("ConfirmPassword"));
 	  driver.findElement(By.name("register-button"));
   }
    public void clickRegister() {
 	   navRegister.click();
    }*/
	//Constructor
	public Registerpage (WebDriver driver)
	{
	this.driver=driver;	
	PageFactory.initElements(driver, this);
	}
	
	//locators
	
	@FindBy(xpath="/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[1]/a")
	 public WebElement naveRegister;
	
	  public void clickNavRegister() {
		  naveRegister.click();
	  }
	  @FindBy(id="gender-male")
	  public WebElement radio;
	 
	  public void clickradio() {
		  radio.click();
	  }
	 
	  @FindBy(name="FirstName")
	  public WebElement setfirstname;
	 
	  public void Setfirstname() {
		  setfirstname.sendKeys(randomString().toUpperCase());
	  }
	 
	  @FindBy(name="LastName")
	  public WebElement setlastname;
	 
	  public void Setlastname()
	  {
		  setlastname.sendKeys(randomString().toUpperCase());
	  }
	 
	  @FindBy(name="Email")
	  public WebElement setemail;
	 
	  public void Setemail() {
		  //setemail.sendKeys(randomString()+"@gmail.com");
		  setemail.sendKeys("mona1235@gmail.com");
	  }
	 
	  String password=randomAlphaNumeric();
	 
	  @FindBy(name="Password")
	  public WebElement setpassword;
	 
	  public void Setpassword()
	  {
		  setpassword.sendKeys(password);
	  }
	   @FindBy(name="ConfirmPassword")
	   public WebElement setconfirmpassword;
	  
	   public void Setconfirmpassword() {
		   setconfirmpassword.sendKeys(password);
	   }
	  
	   @FindBy(name="register-button")
	   public WebElement registerbutton;
	  
	   public void ClickRegisterButton() {
		   registerbutton.click();
	   }
	   @FindBy(xpath="/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]")
	   public WebElement confirmationmessage;
	  
	   public String getConfirmationMessage() {
		   return confirmationmessage.getText();
	   }
	  
	   @FindBy(xpath = "//div[@class='validation-summary-errors']/ul/li")
	   public WebElement errormessage;
	  
	   public String geterrorMessage() {
		   return errormessage.getText();
	   }
	  
	 public String randomString() {
		 String generatdstring=RandomStringUtils.randomAlphabetic(5);
		return generatdstring;
	 }
	  
	 public String randomAlphaNumeric() {
		 String generatdstring=RandomStringUtils.randomAlphabetic(5);
		 String generatdnumber=RandomStringUtils.randomNumeric(3);
		return (generatdstring+"@"+generatdnumber);
	 } 

}
