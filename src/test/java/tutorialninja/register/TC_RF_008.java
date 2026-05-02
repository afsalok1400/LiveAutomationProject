package tutorialninja.register;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.base;
import pages.registerPage;
import temp.GenerateEmailDemo;

public class TC_RF_008 extends base {
	
	
	GenerateEmailDemo email=new GenerateEmailDemo();
	String actualemail=email.genEmail();
	
	@Test
	public void verifyRegisterDiffrentPswrd() {
		
		registerPage register = new registerPage(driver);
		
		register.regisatrationPageEntering();
		register.detailsEntering("Afsal","Ok",actualemail,
								"986532741","1234","abcde");
		register.privacyPolicySlect();
		register.accountCreationBtn();
		
		String actualPswrdErrorMsg="Password confirmation does not match password!";
		Assert.assertTrue(register.availableText().contains(actualPswrdErrorMsg));
		
	}
	

}
