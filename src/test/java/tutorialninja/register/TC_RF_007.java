package tutorialninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_007 {
	
	
	By myAccountBtn=By.xpath("//span[text()='My Account']");
	By registerBtn=By.linkText("Register");
	By registerPage=By.xpath("//ul[@class=\"breadcrumb\"]//a[text()='Register']");
	By loginBtn=By.xpath("//ul[@class=\"dropdown-menu dropdown-menu-right\"]//a[text()='Login']");
	By registerCntnBtn=By.linkText("Continue");
	By registerBtnInLoginPage=By.xpath("//div[@class=\"list-group\"]//a[text()='Register']");
	
	
	@Test
	public void verifyDiffrentWayRegisterPage() {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(myAccountBtn).click();
		driver.findElement(registerBtn).click();
		
		Assert.assertTrue(driver.findElement(registerPage).isDisplayed());
		
		driver.findElement(myAccountBtn).click();
		driver.findElement(loginBtn).click();
		driver.findElement(registerCntnBtn).click();
		
		Assert.assertTrue(driver.findElement(registerPage).isDisplayed());
		
		driver.findElement(myAccountBtn).click();
		driver.findElement(loginBtn).click();
		
		driver.findElement(registerBtnInLoginPage).click();
		
		Assert.assertTrue(driver.findElement(registerPage).isDisplayed());
		
		driver.quit();
	}

}
