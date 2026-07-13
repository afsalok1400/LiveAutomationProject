package tutorialninja.register;

import java.awt.RenderingHints.Key;
import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.base;
import pages.registerPage;
import temp.GenerateEmailDemo;
import util.ExpectedRegiSuccMessages;

public class TC_RF_012 extends base{

	
	
	@Test
	public void Verify_Registering_an_Account_by_using_the_Keyboard_keys() {
		
		registerPage register=new registerPage(driver);
		GenerateEmailDemo email=new GenerateEmailDemo();
		
		register.regisatrationPageEntering();
		
		Actions action=new Actions(driver);
		
		for (int i=1;i<=23;i++)
			action.sendKeys(Keys.TAB).perform();
		
		action.sendKeys("Afsal").pause(Duration.ofSeconds(1))
		.sendKeys(Keys.TAB).sendKeys("ok").pause(Duration.ofSeconds(1))
		.sendKeys(Keys.TAB).sendKeys(email.genEmail()).pause(Duration.ofSeconds(1))
		.sendKeys(Keys.TAB).sendKeys("1234567890").pause(Duration.ofSeconds(1))
		.sendKeys(Keys.TAB).sendKeys("1234").pause(Duration.ofSeconds(1))
		.sendKeys(Keys.TAB).sendKeys("1234").pause(Duration.ofSeconds(1))
		.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1))
		.sendKeys(Keys.LEFT).pause(Duration.ofSeconds(1))
		.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1))
		.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1))
		.sendKeys(Keys.SPACE).pause(Duration.ofSeconds(1))
		.sendKeys(Keys.TAB).pause(Duration.ofSeconds(1))
		.sendKeys(Keys.ENTER).pause(Duration.ofSeconds(1))
		.build()
		.perform();
		
		Assert.assertTrue(register.logoutOptionInRegSuccessPageElement().isDisplayed());
		Assert.assertTrue(register.accountSuccPage().isDisplayed());
		
		
		Assert.assertTrue(register.accountCreationSuccPageMessage().contains(ExpectedRegiSuccMessages.ACCOUNT_SUCCESS_ONE));
		Assert.assertTrue(register.accountCreationSuccPageMessage().contains(ExpectedRegiSuccMessages.ACCOUNT_SUCCESS_TWO));
		Assert.assertTrue(register.accountCreationSuccPageMessage().contains(ExpectedRegiSuccMessages.ACCOUNT_SUCCESS_THREE));
		Assert.assertTrue(register.accountCreationSuccPageMessage().contains(ExpectedRegiSuccMessages.ACCOUNT_SUCCESS_FOUR));
		
	}

}
