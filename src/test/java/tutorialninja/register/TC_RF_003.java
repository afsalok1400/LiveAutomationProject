package tutorialninja.register;


import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_003 {
	
	
	@Test
	public void verifyRegistrWithAllMandatoryField() {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		
		driver.findElement(By.id("input-firstname")).sendKeys("Afsal");
		driver.findElement(By.id("input-lastname")).sendKeys("Ok");
		driver.findElement(By.id("input-email")).sendKeys(generateNewEmail());
		driver.findElement(By.id("input-telephone")).sendKeys("7994837304");
		driver.findElement(By.id("input-password")).sendKeys("1234");
		driver.findElement(By.id("input-confirm")).sendKeys("1234");
		driver.findElement(By.xpath("//input[@name=\"newsletter\"][@value=\"1\"]")).click();
		driver.findElement(By.xpath("//input[@name=\"agree\"]")).click();
		driver.findElement(By.xpath("//input[@value=\"Continue\"]")).click();
		
		Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
		
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class=\"breadcrumb\"]//a[text()=\"Success\"]")).isDisplayed());
		
		String actualHeading=driver.findElement(By.xpath("//div[@id=\"content\"]")).getText();
		
		String expectedHeadingOne="Your Account Has Been Created!";
		String expectedHeadingTwo="Congratulations! Your new account has been successfully created!";
		String expectedHeadingThree="You can now take advantage of member privileges to enhance your online shopping experience with us.";
		String expectedHeadingFour="If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		String expectedHeadingFive="contact us";
		
		Assert.assertTrue(actualHeading.contains(expectedHeadingOne));
		Assert.assertTrue(actualHeading.contains(expectedHeadingTwo));
		Assert.assertTrue(actualHeading.contains(expectedHeadingThree));
		Assert.assertTrue(actualHeading.contains(expectedHeadingFour));
		Assert.assertTrue(actualHeading.contains(expectedHeadingFive));
		
		driver.findElement(By.linkText("Continue")).click();
		
		String expectedAccountMessage="Edit your account information";
		String actualAccountMessage=driver.findElement(By.linkText("Edit your account information")).getText();
		
		
		Assert.assertEquals(expectedAccountMessage,actualAccountMessage );
		
		driver.quit();

	}
	
	public static String generateNewEmail() {
		
		return new Date().toString().replaceAll(" ", "").replaceAll(":", "")+"@gmail.com";
	}

}
