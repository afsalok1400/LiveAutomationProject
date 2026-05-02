package tutorialninja.register;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.base;
import pages.registerPage;

public class TC_RF_009 extends base {
	
	@Test
	public void verifyRegAlreadyExistingEmail() {
		
		registerPage register=new registerPage(driver);
		
		register.regisatrationPageEntering();
		register.detailsEntering("Afsal","Ok","afsalok1400@gmail.com",
				"986532741","1234","abcde");
		register.privacyPolicySlect();
		register.accountCreationBtn();
		
		String actualEmailErrorMsg="Warning: E-Mail Address is already registered!";
	//	System.out.println(actualEmailErrorMsg);
		Assert.assertTrue(register.headerErrorMsg().contains(actualEmailErrorMsg));
	}

}
