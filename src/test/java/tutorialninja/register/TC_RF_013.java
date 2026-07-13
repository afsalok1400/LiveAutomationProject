package tutorialninja.register;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.base;
import pages.registerPage;

public class TC_RF_013 extends base{
	
	
	@Test
	public void Verify_all_the_fields_in_the_Register_Account_page_have_the_proper_placeholders() {
		
		registerPage register=new registerPage(driver);
		
		register.regisatrationPageEntering();
		
		System.out.println(register.placeholderFName());
		System.out.println(register.placeholderLName());
		System.out.println(register.placeholderEmail());
		System.out.println(register.placeholderLTelePhone());
		System.out.println(register.placeholderPswrd());
		System.out.println(register.placeholderCPswrd());
		
		Assert.assertEquals("First Name", register.placeholderFName());
		Assert.assertEquals("Last Name", register.placeholderLName());
		Assert.assertEquals("E-Mail", register.placeholderEmail());
		Assert.assertEquals("Telephone", register.placeholderLTelePhone());
		Assert.assertEquals("Password", register.placeholderPswrd());
		Assert.assertEquals("Password Confirm", register.placeholderCPswrd());
		
	}

}
