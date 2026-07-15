package com.SelFW.MavenProjectDemo.Testcases;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.SelFW.MavenProjectDemo.Base.Browser;
import com.SelFW.MavenProjectDemo.Locators.HomePageLocators;
import com.SelFW.MavenProjectDemo.Locators.LoginPageLocators;
import com.SelFW.MavenProjectDemo.Utility.ExcelUtilities;
import com.aventstack.extentreports.ExtentTest;

public class HomePageTest extends Browser {
	@Test(description = "Testing placing end to end order for one product", priority = 1, enabled = false)
	public void placeOneE2EOrder() throws InterruptedException {
		ExtentTest test = reports.createTest("One End to End Order");
		try {

			LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
			loginPageLocators.enterCredentials(prop.getProperty("username"), prop.getProperty("password"));

			HomePageLocators homePageLocators = new HomePageLocators(driver);
			String invPrice = homePageLocators.selectAnItem();
			System.out.println("Inventory price: " + invPrice);
			click(homePageLocators.backToProductsButton);
			click(homePageLocators.cartImage);
			String cartHeader = getTextFromElement(homePageLocators.cartHeader).trim();
			Assert.assertEquals(cartHeader, "Your Cart");
			test.pass("Cart Header validated: "+cartHeader, getScreenshot());

			String invItemPrice = getTextFromElement(homePageLocators.invCartPrice);
			Assert.assertEquals(invItemPrice, invPrice);
			test.pass("Price in cart matched: "+invPrice);
			
			click(homePageLocators.checkoutButton);
			Assert.assertEquals(getTextFromElement(homePageLocators.cartHeader).trim(), "Checkout: Your Information");
			test.pass("Checkout header validated "+getTextFromElement(homePageLocators.cartHeader).trim(), getScreenshot());

			Map<String, String> testDataMap = ExcelUtilities.getUserAddressDataFromExcel("Address1");
			homePageLocators.enterUserAddress(testDataMap.get("First Name"), testDataMap.get("Last Name"),
					testDataMap.get("Postal Code"));
			Thread.sleep(Duration.ofSeconds(3));
			click(homePageLocators.continueButton);

			Thread.sleep(Duration.ofSeconds(5));
			
			Assert.assertEquals(getTextFromElement(homePageLocators.title).trim(), "Checkout: Overview");
			test.pass("Title validated "+getTextFromElement(homePageLocators.title).trim(), getScreenshot());
			Assert.assertEquals(getTextFromElement(homePageLocators.invCartPrice).trim(), invPrice);
			test.pass("Price on checkout page validated: "+ invPrice);
			
			String itemTotalString = getTextFromElement(homePageLocators.itemTotalField);
			float itemTotal = Float.parseFloat(itemTotalString.substring(itemTotalString.indexOf("$")+1));
			
			String taxString = getTextFromElement(homePageLocators.taxField);
			float tax = Float.parseFloat(taxString.substring(taxString.indexOf("$")+1));
			
			String totalString = getTextFromElement(homePageLocators.totalField);
			float total = Float.parseFloat(totalString.substring(totalString.indexOf("$")+1));
			Assert.assertEquals(total, itemTotal+tax);
			test.pass("Total Price after tax calculated correctly "+ totalString);
			
			click(homePageLocators.finishButton);
			Assert.assertEquals(getTextFromElement(homePageLocators.completeHeader), "Thank you for your order!");
			test.pass("Title after placing order validated: "+getTextFromElement(homePageLocators.completeHeader), getScreenshot());
		} catch (Throwable e) {
			test.fail(e.getMessage());
		}
	}

	@Test(description = "Testing placing end to end order for two product ", priority = 2, enabled = false)
	public void placeTwoE2EOrder() throws InterruptedException {
		ExtentTest test = reports.createTest("Two End to End Order");
		try {

			LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
			loginPageLocators.enterCredentials(prop.getProperty("visualusername"), prop.getProperty("password"));

			HomePageLocators homePageLocators = new HomePageLocators(driver);
			int itemsInCart = Integer.parseInt(homePageLocators.addToCartTwoItems());
			click(homePageLocators.cartImage);

			String cartHeader = getTextFromElement(homePageLocators.cartHeader).trim();
			Assert.assertEquals(cartHeader, "Your Cart");
			test.pass("Cart Header validated: "+cartHeader, getScreenshot());
			
			List<WebElement> webEles = getWebElements(homePageLocators.itemQuantityIndividual);
			int totalItemsInCart = 0;
			
			for (WebElement element : webEles) {
				totalItemsInCart += Integer.parseInt(element.getText());
			}
			
			int itemsInShoppingCart = Integer.parseInt(getTextFromElement(homePageLocators.shoppingCartBadge));
			Assert.assertEquals(itemsInShoppingCart, totalItemsInCart);
			test.pass("Items in cart matched: "+itemsInShoppingCart);
			
			click(homePageLocators.checkoutButton);
			Assert.assertEquals(getTextFromElement(homePageLocators.cartHeader).trim(), "Checkout: Your Information");
			test.pass("Checkout header validated "+getTextFromElement(homePageLocators.cartHeader).trim(), getScreenshot());

			Map<String, String> testDataMap = ExcelUtilities.getUserAddressDataFromExcel("Address1");
			homePageLocators.enterUserAddress(testDataMap.get("First Name"), testDataMap.get("Last Name"),
					testDataMap.get("Postal Code"));
			Thread.sleep(Duration.ofSeconds(3));
			click(homePageLocators.continueButton);

			Assert.assertEquals(getTextFromElement(homePageLocators.title).trim(), "Checkout: Overview");
			test.pass("Title validated "+getTextFromElement(homePageLocators.title).trim(), getScreenshot());

			String itemTotalString = getTextFromElement(homePageLocators.itemTotalField);
			float itemTotal = Float.parseFloat(itemTotalString.substring(itemTotalString.indexOf("$")+1));
			
			String taxString = getTextFromElement(homePageLocators.taxField);
			float tax = Float.parseFloat(taxString.substring(taxString.indexOf("$")+1));
			
			String totalString = getTextFromElement(homePageLocators.totalField);
			float total = Float.parseFloat(totalString.substring(totalString.indexOf("$")+1));
			Assert.assertEquals(total, itemTotal+tax);
			test.pass("Total Price after tax calculated correctly "+ totalString);
			
			click(homePageLocators.finishButton);
			Assert.assertEquals(getTextFromElement(homePageLocators.completeHeader), "Thank you for your order!");
			test.pass("Title after placing order validated: "+getTextFromElement(homePageLocators.completeHeader), getScreenshot());
		} catch (Throwable e) {
			test.fail(e.getMessage());
		}
	}
	
	@Test(description = "Testing Add, remove, add item in cart ", priority = 3, enabled = false)
	public void addRemoveAddItemInCart() throws InterruptedException{
		ExtentTest test = reports.createTest("Add, remove, add item in cart");
		try {
			LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
			loginPageLocators.enterCredentials(prop.getProperty("username"), prop.getProperty("password"));
			
			HomePageLocators homePageLocators = new HomePageLocators(driver);
			int itemsInCart = Integer.parseInt(homePageLocators.addAllItems());
			click(homePageLocators.cartImage);
			
			List<WebElement> webEles = getWebElements(homePageLocators.itemQuantityIndividual);
			int totalItemsInCart = 0;
			
			for (WebElement element : webEles) {
				totalItemsInCart += Integer.parseInt(element.getText());
			}
			Assert.assertEquals(itemsInCart, totalItemsInCart);
			test.pass("Items in cart matched: "+itemsInCart, getScreenshot());
			
			homePageLocators.removeAllSelectedItems();
			
			if((driver.findElements(homePageLocators.shoppingCartBadge)).size() == 0) {
				itemsInCart = 0;
			}
			Assert.assertEquals(itemsInCart, 0);
			
			test.pass("Items in cart matched: "+ 0, getScreenshot());
			
			click(homePageLocators.continueShoppingButton);
			itemsInCart = Integer.parseInt(homePageLocators.addToCartTwoItems());
			click(homePageLocators.cartImage);
			
			
			webEles = getWebElements(homePageLocators.itemQuantityIndividual);
			totalItemsInCart = 0;
			
			for (WebElement element : webEles) {
				totalItemsInCart += Integer.parseInt(element.getText());
			}
			Assert.assertEquals(itemsInCart, totalItemsInCart);
			test.pass("Items in cart matched: "+totalItemsInCart, getScreenshot());
			
		}
		catch (Throwable e) {
			test.fail(e.getMessage());
		}
	}
	@Test(description = "Testing Add all items and checkout ", priority = 4, enabled = false)
	public void addAllItemsCheckout() throws InterruptedException{
		ExtentTest test = reports.createTest("Add all items and checkout");
		try {
			LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
			loginPageLocators.enterCredentials(prop.getProperty("username"), prop.getProperty("password"));
			
			HomePageLocators homePageLocators = new HomePageLocators(driver);
			int itemsInCart = Integer.parseInt(homePageLocators.addAllItems());
			click(homePageLocators.cartImage);
			
			List<WebElement> webEles = getWebElements(homePageLocators.itemQuantityIndividual);
			int totalItemsInCart = 0;
			
			for (WebElement element : webEles) {
				totalItemsInCart += Integer.parseInt(element.getText());
			}
			Assert.assertEquals(itemsInCart, totalItemsInCart);
			test.pass("Items in cart matched: "+totalItemsInCart);
			
			click(homePageLocators.checkoutButton);
			Map<String, String> testDataMap = ExcelUtilities.getUserAddressDataFromExcel("Address1");
			homePageLocators.enterUserAddress(testDataMap.get("First Name"), testDataMap.get("Last Name"),
					testDataMap.get("Postal Code"));
			Thread.sleep(Duration.ofSeconds(3));
			click(homePageLocators.continueButton);
			
			
			Assert.assertEquals(getTextFromElement(homePageLocators.title).trim(), "Checkout: Overview");
			test.pass("Title matched : "+getTextFromElement(homePageLocators.title).trim(), getScreenshot());
			
			
		}
		catch (Throwable e) {
			test.fail(e.getMessage());
		}
	}
	@Test(description = "Testing no item and checkout ", priority = 5, enabled = false)
	public void addItemsCheckout() throws InterruptedException{
		ExtentTest test = reports.createTest("Add no item and checkout");
		try {
			LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
			loginPageLocators.enterCredentials(prop.getProperty("username"), prop.getProperty("password"));
			
			HomePageLocators homePageLocators = new HomePageLocators(driver);
			homePageLocators.removeAllSelectedItems();
			click(homePageLocators.cartImage);
			
			List<WebElement> webEles = getWebElements(homePageLocators.itemQuantityIndividual);
			int totalItemsInCart = 0;
			
			for (WebElement element : webEles) {
				totalItemsInCart += Integer.parseInt(element.getText());
			}
			Assert.assertEquals(0, totalItemsInCart);
			test.pass("Items in cart matched: "+totalItemsInCart);
			
			click(homePageLocators.checkoutButton);
			Map<String, String> testDataMap = ExcelUtilities.getUserAddressDataFromExcel("Address1");
			homePageLocators.enterUserAddress(testDataMap.get("First Name"), testDataMap.get("Last Name"),
					testDataMap.get("Postal Code"));
			Thread.sleep(Duration.ofSeconds(3));
			click(homePageLocators.continueButton);
			
			
			Assert.assertEquals(getTextFromElement(homePageLocators.title).trim(), "Checkout: Overview");
			test.pass("Title matched : "+getTextFromElement(homePageLocators.title).trim(), getScreenshot());
			
			String totalString = getTextFromElement(homePageLocators.totalField);
			float total = Float.parseFloat(totalString.substring(totalString.indexOf("$")+1));
			Assert.assertEquals(total, 0);
			test.pass("Total Price after tax calculated correctly "+ totalString);
			
			click(homePageLocators.finishButton);
			
			
		}
		catch (Throwable e) {
			test.fail(e.getMessage());
		}
	}
	@Test(description = "Testing Add all items and cancel at Your Information ", priority = 6, enabled = true)
	public void addAllItemsCancel() throws InterruptedException{
		ExtentTest test = reports.createTest("Add all items and cancel at Your Information");
		try {
			LoginPageLocators loginPageLocators = new LoginPageLocators(driver);
			loginPageLocators.enterCredentials(prop.getProperty("username"), prop.getProperty("password"));
			
			HomePageLocators homePageLocators = new HomePageLocators(driver);
			int itemsInCartBefore = Integer.parseInt(homePageLocators.addAllItems());
			click(homePageLocators.cartImage);
			
			List<WebElement> webEles = getWebElements(homePageLocators.itemQuantityIndividual);
			int totalItemsInCart = 0;
			
			for (WebElement element : webEles) {
				totalItemsInCart += Integer.parseInt(element.getText());
			}
			Assert.assertEquals(itemsInCartBefore, totalItemsInCart);
			test.pass("Items in cart matched: "+totalItemsInCart);
			
			click(homePageLocators.checkoutButton);
			
			Thread.sleep(Duration.ofSeconds(3));
			click(homePageLocators.cancelButton);
			
			webEles = getWebElements(homePageLocators.itemQuantityIndividual);
			int totalItemsInCartAfter = 0;
			
			for (WebElement element : webEles) {
				totalItemsInCartAfter += Integer.parseInt(element.getText());
			}
			Assert.assertEquals(itemsInCartBefore, totalItemsInCartAfter);
			test.pass("Items in cart matched after cancellation: "+totalItemsInCartAfter);
			
			
			
		}
		catch (Throwable e) {
			test.fail(e.getMessage());
		}
	}

}
