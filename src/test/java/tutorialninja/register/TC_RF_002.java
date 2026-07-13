package tutorialninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_RF_002 {

	public static void main(String[] args) {
		
		//since we don't have any real time Email system available for this we used amazon website
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		driver.findElement(By.xpath("//div[@id=\"nav-link-accountList\"]")).click();
		driver.findElement(By.id("ap_email_login")).sendKeys("afsalok1400@gmail.com");
		driver.findElement(By.xpath("//input[@aria-labelledby=\"continue-announce\"]")).click();
		driver.findElement(By.id("auth-fpp-link-bottom")).click();
		driver.findElement(By.id("continue")).click();
		
		String appPassCode="adlr ddhs ogjm bwzg";
		
		driver.quit();

	}

}
