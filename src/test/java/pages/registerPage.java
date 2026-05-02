package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class registerPage {
	
	WebDriver driver;

	public registerPage (WebDriver driver) {
		this.driver=driver;
	}
	
	By myAccountBtn=By.xpath("//span[text()='My Account']");
	By registerBtn=By.linkText("Register");
	By firstNameField=By.id("input-firstname");
	By lastNameField=By.id("input-lastname");
	By emailField=By.id("input-email");
	By teleField=By.id("input-telephone");
	By passwordField=By.id("input-password");
	By cnfrmPasswordField=By.id("input-confirm");
	By newsLetterRadioYes=By.xpath("//input[@name=\"newsletter\"][@value=\"1\"]");
	By newsLetterRadioNo=By.xpath("//input[@name=\"newsletter\"][@value=\"0\"]");
	By privacyPolicyCheckBox=By.xpath("//input[@name=\"agree\"]");
	By accountCreationBtn=By.xpath("//input[@value=\"Continue\"]");
	By availableTextRegPage=By.xpath("//div[@id=\"content\"]");
	By headerErrorMsg=By.xpath("//div[@class=\"alert alert-danger alert-dismissible\"]");
	
	public void regisatrationPageEntering() {
		driver.findElement(myAccountBtn).click();
		driver.findElement(registerBtn).click();
	}
	
	public void detailsEntering(String fName,String lName, String email,
								String telphone, String pswrd,
								String cnfrmpswrd) {
		driver.findElement(firstNameField).sendKeys(fName);
		driver.findElement(lastNameField).sendKeys(lName);
		driver.findElement(emailField).sendKeys(email);
		driver.findElement(teleField).sendKeys(telphone);
		driver.findElement(passwordField).sendKeys(pswrd);
		driver.findElement(cnfrmPasswordField).sendKeys(cnfrmpswrd);
	}
	public void newsLetterYesSelect() {
		driver.findElement(newsLetterRadioYes).click();
	}
	public void newsLetterNoSelect() {
		driver.findElement(newsLetterRadioNo).click();
	}
	public void privacyPolicySlect() {
		driver.findElement(privacyPolicyCheckBox).click();
		
	}
	public void accountCreationBtn() {
		driver.findElement(accountCreationBtn).click();
	}
	public String availableText() {
		return driver.findElement(availableTextRegPage).getText();
	}
	public String headerErrorMsg() {
		return driver.findElement(headerErrorMsg).getText();
	}

}
