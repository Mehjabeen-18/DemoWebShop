package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseclass.baseclass;
import pages.Registerpage;

public class Testregisterpage extends baseclass {
	
	@Test
	
	public void Testclickregisterpage()
	{
		 Registerpage RP=  new Registerpage(driver);
		 RP.clickNavRegister();
		 RP.clickradio();		
		 RP.Setfirstname();
		 RP.Setlastname();
		 RP.Setemail();
		 RP.Setpassword();
		 RP.Setconfirmpassword();
		 RP.ClickRegisterButton();
		 Assert.assertEquals(RP.getConfirmationMessage(), "Your registration completed");
	}
	
	@Test
	public void TestExistingEmail() {
		 Registerpage rp=  new Registerpage(driver);
        rp.clickNavRegister();
        rp.clickradio();
        rp.Setfirstname();
		 rp.Setlastname();
		 rp.Setemail();
		 rp.Setpassword();
		 rp.Setconfirmpassword();
		 rp.ClickRegisterButton();
		 Assert.assertEquals(rp.geterrorMessage(), "The specified email already exists");
       
		
	}
}
