package tutorialninja.register;

import java.io.File;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.base;
import pages.registerPage;
import org.openqa.selenium.TakesScreenshot;

public class TC_RF_010 extends base{
	
	@Test
	public void verifyRegisterInvalidEmail() throws InterruptedException {
		
		registerPage register=new registerPage(driver);
		
		register.regisatrationPageEntering();
		
		register.detailsEntering("Afsal","Ok","afsalok@gmail",
				"986532741","1234","abcde");
		register.newsLetterYesSelect();
		register.privacyPolicySlect();
		register.accountCreationBtn();
		
		String expectedEmailError="E-Mail Address does not appear to be valid!";
		Assert.assertTrue(register.availableText().contains(expectedEmailError));
		
	}

}
