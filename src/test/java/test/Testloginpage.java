package test;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseclass.baseclass;
import pages.Loginpage;

public class Testloginpage extends baseclass{
	
	@Test (priority = 2)
	
	public void testclickONloginpage() 
	{
		Loginpage LP=new Loginpage(driver);
		LP.clickNavlogin();
		LP.SetEmail("mona5@gmail.com");
	    LP.SetPassword("123@qw");
		LP.ClickloginBtn();
		
	}  

	@Test (priority = 1)
	 public void testinvalidemail()
	 {
			Loginpage LP=new Loginpage(driver);
            LP.clickNavlogin();
			LP.ClickloginBtn();
			Assert.assertEquals(LP.Geterrormsg(), "No customer account found");
	 }
}
