package tutorialninja.register;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.base;
import pages.registerPage;

public class TC_RF_016 extends base{
	
	@Test
	public void Verify_Mandatory_fields_in_Register_Account_page_not_accepting_spaces() {
		
		registerPage register=new registerPage(driver);
		
		register.regisatrationPageEntering();
		
		register.detailsEntering(" ", " ", " ", " ", " ", " ");
		
		register.newsLetterYesSelect();
		
		register.privacyPolicySlect();
		
		register.accountCreationBtn();
		
		String expctedfirstNameErrorMsg="First Name must be between 1 and 32 characters!";
		String expctedsecondtNameErrorMsg="First Name must be between 1 and 32 characters!";
		String expctedemailErrorMsg="First Name must be between 1 and 32 characters!";
		String expctedTelePhoneErrorMsg="First Name must be between 1 and 32 characters!";
		String expctedPswrdErrorMsg="First Name must be between 1 and 32 characters!";
		
		
		Assert.assertTrue(register.fieldsetErrorMessages().contains(expctedfirstNameErrorMsg));
		Assert.assertTrue(register.fieldsetErrorMessages().contains(expctedsecondtNameErrorMsg));
		Assert.assertTrue(register.fieldsetErrorMessages().contains(expctedemailErrorMsg));
		Assert.assertTrue(register.fieldsetErrorMessages().contains(expctedTelePhoneErrorMsg));
		Assert.assertTrue(register.fieldsetErrorMessages().contains(expctedPswrdErrorMsg));
	}

}
