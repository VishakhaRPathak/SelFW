package com.SelFW.MavenProjectDemo.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageLocators {
	WebDriver driver;
//	@FindBy()
	By username = By.id("user-name");
	By password = By.name("password");
	By loginButton = By.id("login-button");
	By errorMsg = By.className("error-message-container");
//	By errorMsg = By.cssSelector("//h3[@data-test='error']");
	
	public LoginPageLocators(WebDriver driver){
		this.driver = driver;
	}
	public void enterCredentials(String name, String pwd) {
		driver.findElement(username).sendKeys(name);
		driver.findElement(password).sendKeys(pwd);
		driver.findElement(loginButton).click();
		
	}
	public String getErrorMessage() {
		return driver.findElement(errorMsg).getText();
	}
}
