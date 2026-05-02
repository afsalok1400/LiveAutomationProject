package tutorialninja.register;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_001 {
	
	
	@Test
	public void verifyRegistringWithMandotoryFields() {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		
		driver.findElement(By.id("input-firstname")).sendKeys("Afsal");
		driver.findElement(By.id("input-lastname")).sendKeys("Ok");
		driver.findElement(By.id("input-email")).sendKeys(generateNewEmail());
		driver.findElement(By.id("input-telephone")).sendKeys("7994837304");
		driver.findElement(By.id("input-password")).sendKeys("1234");
		driver.findElement(By.id("input-confirm")).sendKeys("1234");
		driver.findElement(By.xpath("//input[@name=\"agree\"]")).click();
		driver.findElement(By.xpath("//input[@value=\"Continue\"]")).click();
		
		Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
		
		String ExpectedHeading="Your Account Has Been Created!";
		
		Assert.assertEquals(driver.findElement(By.xpath("//div[@id=\"content\"]//h1")).getText(),ExpectedHeading);
		
		String ExpectedProperDetailsOne="Congratulations! Your new account has been successfully created!";
		String ExpectedProperDetailsTwo="You can now take advantage of member privileges to enhance your online shopping experience with us.";
		String ExpectedProperDetailsThree="If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		String ExpectedProperDetailsFour="contact us.";
		
		String actualProperDetails=driver.findElement(By.id("content")).getText();
		
		Assert.assertTrue(actualProperDetails.contains(ExpectedProperDetailsOne));
		Assert.assertTrue(actualProperDetails.contains(ExpectedProperDetailsTwo));
		Assert.assertTrue(actualProperDetails.contains(ExpectedProperDetailsThree));
		Assert.assertTrue(actualProperDetails.contains(ExpectedProperDetailsFour));
		
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
		
		Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());
		
		//driver.quit();
	}
	
	public static String generateNewEmail() {
		
		return new Date().toString().replaceAll(" ", "").replaceAll(":", "")+"@gmail.com";
	}

}
