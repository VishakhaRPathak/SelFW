package com.SelFW.MavenProjectDemo.Testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.SelFW.MavenProjectDemo.Base.Browser;
import com.SelFW.MavenProjectDemo.Locators.LoginPageLocators;
import com.SelFW.MavenProjectDemo.Utility.TestingData;
import com.aventstack.extentreports.ExtentTest;

public class LoginPageTest extends Browser {
	@Test(description = "Verify user enters valid credentials")
	public void verifySuccessfulLogin() {
		ExtentTest test = reports.createTest("Verify successful login");
		try {
			test.info("URL: " + driver.getCurrentUrl());

			String title = driver.getTitle();
			Assert.assertEquals(title, "Swag Labs");
			test.pass("Title is validated successfully " + title, getScreenshot());

			LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
			loginPageLocators.enterCredentials(prop.getProperty("username"), prop.getProperty("password"));
			test.pass("Login is successful ", getScreenshot());
		} catch (Throwable e) {
			test.fail("Test failed " + e.getMessage(), getScreenshot());
		}
	}
//	@Test(description = "Verify user enters invalid username")
//	public void verifyInvalidUsername() {
//		
//		LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
//		loginPageLocators.enterCredentials("ABCD", prop.getProperty("password"));
//		String actualErrorMessage = loginPageLocators.getErrorMessage();
//		Assert.assertEquals(actualErrorMessage, "Epic sadface: Username and password do not match any user in this service ");
//	}
//	@Test(description = "Verify user enters invalid password")
//	public void verifyInvalidPassword() {
//		
//		LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
//		loginPageLocators.enterCredentials(prop.getProperty("username"), "ABCD");
//		String actualErrorMessage = loginPageLocators.getErrorMessage();
//		Assert.assertEquals(actualErrorMessage, "Epic sadface: Username and password do not match any user in this service ");
//	}
//	@Test(description = "Verify user enters invalid username, password")
//	public void verifyInvalidUsenamePassword() {
//		
//		LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
//		loginPageLocators.enterCredentials("ABCD", "ABCD");
//		String actualErrorMessage = loginPageLocators.getErrorMessage();
//		Assert.assertEquals(actualErrorMessage, "Epic sadface: Username and password do not match any user in this service ");
//	}

	@Test(description = "Verify user enters invalid username, password", dataProvider = "InvalidCredentialsData", dataProviderClass = com.SelFW.MavenProjectDemo.Utility.TestingData.class)
	public void verifyInvalidCredentials(String usernameData, String passwordData) {
		ExtentTest test = reports.createTest("Verify login with invalid credentials");
		try {
			test.info("URL:" + driver.getCurrentUrl());
			test.info("User name: " + usernameData + " Password: " + passwordData);
			LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
			loginPageLocators.enterCredentials(usernameData, passwordData);
			String actualErrorMessage = loginPageLocators.getErrorMessage();
			Assert.assertEquals(actualErrorMessage,
					"Epic sadface: Username and password do not match any user in this service");
			test.pass("Validated- Invalid login message: " + actualErrorMessage, getScreenshot());
		} catch (Throwable e) {
			test.fail("Test failed " + e.getMessage(), getScreenshot());
		}
	}
	
	@Test(description = "Verify locked_out_user")
	public void verifyLockedOutUser() {
		ExtentTest test = reports.createTest("Verify locked_out_user");
		try {
			LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
			loginPageLocators.enterCredentials(prop.getProperty("lockedusername"), prop.getProperty("password"));
			String actualErrorMessage = loginPageLocators.getErrorMessage();
			Assert.assertEquals(actualErrorMessage,
					"Epic sadface: Sorry, this user has been locked out.");
			test.pass("Validated- Locked_out_user: " + actualErrorMessage, getScreenshot());
		}
		catch(Throwable e) {
			test.fail("Test failed" + e.getMessage(), getScreenshot());
		}
	}

}
