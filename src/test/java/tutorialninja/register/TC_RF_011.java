package tutorialninja.register;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.base;
import pages.registerPage;
import temp.GenerateEmailDemo;

public class TC_RF_011 extends base{
	
	@Test(dataProvider = "getInvalidPhone")
	public void Verify_Registering_an_Account_by_providing_an_invalid_phone_number(String invldPhone) {
		
		registerPage register=new registerPage(driver);
		GenerateEmailDemo email=new GenerateEmailDemo();
		
		register.regisatrationPageEntering();
		
		register.detailsEntering("Arun",
								"Motoori",
								email.genEmail(),
								invldPhone,
								"12345",
								"12345");
		
		register.newsLetterYesSelect();
		
		register.privacyPolicySlect();
		
		register.accountCreationBtn();
		
		String expctedInvalidPhonewarningMessage="TelePhone number does not appear to be valid";
		
		
		Assert.assertEquals(register.actualInvalidPhonewarningMessage(), expctedInvalidPhonewarningMessage);
		
		
	}
	
	@DataProvider 
	public Object[][]getInvalidPhone(){
		
		Object [][]invalidPhone=new Object[2][1];
		invalidPhone[0][0]="111";
		invalidPhone[1][0]="abcde";
		return invalidPhone;
		
	}


}
