package tutorialninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_004 {
	
	By myAccountBtn=By.xpath("//span[text()='My Account']");
	By registerBtn=By.linkText("Register");
	By accountCreationBtn=By.xpath("//input[@value=\"Continue\"]");
	By warningMeassage=By.cssSelector(".alert.alert-danger.alert-dismissible");
	By personalDetailsWarningMessage=By.cssSelector(".form-horizontal");
	
	@Test
	public void verifyRegistarWithoutAnyValue() {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(myAccountBtn).click();
		driver.findElement(registerBtn).click();
		driver.findElement(accountCreationBtn).click();
		
		String warningMeassageString=driver.findElement(warningMeassage).getText();
		String personalDetailsWarningMessageString=driver.findElement(personalDetailsWarningMessage).getText();
		
		
		String actualErrorMessage="Warning: You must agree to the Privacy Policy!";
		String actualFirstNameErrorMessage="First Name must be between 1 and 32 characters!";
		String actualLastNameErrorMessage="Last Name must be between 1 and 32 characters!";
		String actualMailNameErrorMessage="E-Mail Address does not appear to be valid!";
		String actualTeleNameErrorMessage="Telephone must be between 3 and 32 characters!";
		String actualPasswordNameErrorMessage="Password must be between 4 and 20 characters!";
		
		Assert.assertTrue(actualErrorMessage.contains(warningMeassageString));
		Assert.assertTrue(personalDetailsWarningMessageString.contains(actualFirstNameErrorMessage));
		Assert.assertTrue(personalDetailsWarningMessageString.contains(actualLastNameErrorMessage));
		Assert.assertTrue(personalDetailsWarningMessageString.contains(actualMailNameErrorMessage));
		Assert.assertTrue(personalDetailsWarningMessageString.contains(actualTeleNameErrorMessage));
		Assert.assertTrue(personalDetailsWarningMessageString.contains(actualPasswordNameErrorMessage));
		
		System.out.println(personalDetailsWarningMessageString);
		
		driver.quit();

	}

}
