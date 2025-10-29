package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	public WebDriver driver;
	public Homepage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@class='hover']")
	public WebElement bookMenu;
	
	@FindBy(xpath = "//div[@class='master-wrapper-content']//div[1]//div[1]//div[2]//div[3]//div[2]//input[1]")
	public WebElement addToCart;
	
	@FindBy(id = "//span[@class='cart-qty']")
	public WebElement cartLink;
	
	
	@FindBy(xpath = "//div[@id='bar-notification']") 
	public WebElement addToCartMsg;
	
	
	
}
	