package tutorialninja.register;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_005 {
	
	By myAccountBtn=By.xpath("//span[text()='My Account']");
	By registerBtn=By.linkText("Register");
	By firstNameField=By.id("input-firstname");
	By lastNameField=By.id("input-lastname");
	By emailField=By.id("input-email");
	By teleField=By.id("input-telephone");
	By passwordField=By.id("input-password");
	By cnfrmPasswordField=By.id("input-confirm");
	By newsLetterRadioYes=By.xpath("//input[@name=\"newsletter\"][@value=\"1\"]");
	By agreeBtn=By.xpath("//input[@name=\"agree\"]");
	By accountCreationBtn=By.xpath("//input[@value=\"Continue\"]");
	By accountContinueBtn=By.linkText("Continue");
	By newsLetterFieldBtn=By.linkText("Subscribe / unsubscribe to newsletter");
	By newsLetterRadioNo=By.xpath("//input[@name=\"newsletter\"][@value=\"0\"]");
	By newsLetterPageField=By.xpath("//ul[@class=\"breadcrumb\"]//a[text()='Newsletter']");
	
	@Test
	public void verifyRegisterNewLetterYes() {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(myAccountBtn).click();
		driver.findElement(registerBtn).click();
		driver.findElement(firstNameField).sendKeys("Afsal");
		driver.findElement(lastNameField).sendKeys("Ok");
		driver.findElement(emailField).sendKeys(generateNewEmail());
		driver.findElement(teleField).sendKeys("987654321");
		driver.findElement(passwordField).sendKeys("1234");
		driver.findElement(cnfrmPasswordField).sendKeys("1234");
		driver.findElement(newsLetterRadioYes).click();
		driver.findElement(agreeBtn).click();
		driver.findElement(accountCreationBtn).click();
		driver.findElement(accountContinueBtn).click();
		driver.findElement(newsLetterFieldBtn).click();
		
		Assert.assertTrue(driver.findElement(newsLetterPageField).isDisplayed());
		
		Assert.assertTrue(driver.findElement(newsLetterRadioYes).isSelected());
		
		System.out.println(driver.findElement(newsLetterRadioYes).isSelected());
		
		driver.quit();

	}
	
	public static String generateNewEmail() {
		
		return new Date().toString().replaceAll(" ", "").replaceAll(":", "")+"@gmail.com";
	}

}
