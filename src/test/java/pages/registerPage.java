 package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class registerPage {
	
	WebDriver driver;
	JavascriptExecutor jse;

	public registerPage (WebDriver driver) {
		this.driver=driver;
		this.jse = (JavascriptExecutor) driver;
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
	By formContent=By.xpath("//form[@class=\"form-horizontal\"]");
	By actualInvalidPhonewarningMessage=By.xpath("//input[@id=\"input-telephone\"]/following-sibling::div");
	By logoutOptionInRegSuccessPage=By.xpath("//div[@class=\"list-group\"]//a[text()='Logout']");
	By accountSuccPage=By.xpath("//ul[@class=\"breadcrumb\"]//a[text()='Success']");
	By accountSuccPageMessage=By.id("content");
	
	By firstNameLabel=By.cssSelector("label[for=\"input-firstname\"]"); 
	By secondNameLabel=By.cssSelector("label[for=\"input-lastname\"]");
	By emailLabel=By.cssSelector("label[for=\"input-email\"]");
	By telePhoneLabel=By.cssSelector("label[for=\"input-telephone\"]");
	By pswrdLabel=By.cssSelector("label[for=\"input-password\"]");
	By cnfrmPswrdLabel=By.cssSelector("label[for=\"input-confirm\"]"); 
	By privacyPolicyLabel=By.cssSelector("div[class=\"pull-right\"]");
	
	By fieldsetErrorMessages=By.id("account");
	
	
	public void regisatrationPageEntering() {
		driver.findElement(myAccountBtn).click();
		driver.findElement(registerBtn).click();
	}
	
	public String placeholderFName() {return driver.findElement(firstNameField).getAttribute("placeholder");}
	
	public String placeholderLName() {return driver.findElement(lastNameField).getAttribute("placeholder");}
	
	public String placeholderEmail() {return driver.findElement(emailField).getAttribute("placeholder");}
	
	public String placeholderLTelePhone() {return driver.findElement(teleField).getAttribute("placeholder");}
	
	public String placeholderPswrd() {return driver.findElement(passwordField).getAttribute("placeholder");}
	
	public String placeholderCPswrd() {return driver.findElement(cnfrmPasswordField).getAttribute("placeholder");}
	
	
	public void detailsEntering(String fName,
								String lName, 
								String email,
								String telphone, 
								String pswrd,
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
	public WebElement formContent() {
		return driver.findElement(formContent);
	}
	public String actualInvalidPhonewarningMessage() {
		return driver.findElement(actualInvalidPhonewarningMessage).getText();
		
	}
	public WebElement logoutOptionInRegSuccessPageElement() {
		return driver.findElement(logoutOptionInRegSuccessPage);
	}
	
	public WebElement accountSuccPage() {
		return driver.findElement(accountSuccPage);
	}
	public String accountCreationSuccPageMessage() {
		return driver.findElement(accountSuccPageMessage).getText();
		
	}
	
	
	public String firstNameLabelSymbolContent() {
		
		WebElement fnameLabel=driver.findElement(firstNameLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", fnameLabel);
		
	}
	
	public String firstNameLabelSymbolColor() {
		
		WebElement fnameLabel=driver.findElement(firstNameLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('color');", fnameLabel);
		
	}
	
	public String secondNameLabelSymbolContent() {
		
		WebElement snameLabel=driver.findElement(secondNameLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", snameLabel);
		
	}
	
	public String secondNameLabelSymbolColor() {
		
		WebElement snameLabel=driver.findElement(secondNameLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('color');", snameLabel);
		
	}
	
	public String emailLabelSymbolContent() {
		
		WebElement emailLabels=driver.findElement(emailLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", emailLabels);
		
	}
	
	public String emailLabelSymbolColor() {
		
		WebElement emailLabels=driver.findElement(emailLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('color');", emailLabels);
		
	}
	
	public String telePhoneLabelSymbolContent() {
		
		WebElement Labels=driver.findElement(telePhoneLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", Labels);
		
	}
	
	public String telePhoneLabelSymbolColor() {
		
		WebElement Labels=driver.findElement(telePhoneLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('color');", Labels);
		
	}
	
	public String pswrdLabelSymbolContent() {
		
		WebElement Labels=driver.findElement(pswrdLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", Labels);
		
	}
	
	public String pswrdPhoneLabelSymbolColor() {
		
		WebElement Labels=driver.findElement(pswrdLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('color');", Labels);
		
	}
	
	public String cnfrmpswrdLabelSymbolContent() {
		
		WebElement Labels=driver.findElement(cnfrmPswrdLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", Labels);
		
	}
	
	public String cnfrmpswrdPhoneLabelSymbolColor() {
		
		WebElement Labels=driver.findElement(cnfrmPswrdLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('color');", Labels);
		
	}
	
	public String privacyPolicyLabelSymbolContent() {
		
		WebElement Labels=driver.findElement(privacyPolicyLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", Labels);
		
	}
	
	public String privacyPolicyLabelSymbolColor() {
		
		WebElement Labels=driver.findElement(privacyPolicyLabel);
		return (String) jse.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('color');", Labels);
		
	}
	
	public String fieldsetErrorMessages() {
		return driver.findElement(fieldsetErrorMessages).getText();
	}

}
