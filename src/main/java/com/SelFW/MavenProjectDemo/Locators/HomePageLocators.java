package com.SelFW.MavenProjectDemo.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePageLocators {
	WebDriver driver;
	
	By bikeLightItem = By.xpath("//div[text()='Sauce Labs Bike Light']");
	By backpackItem = By.xpath("//div[text()='Sauce Labs Backpack']");
	By backpackAddToCart = By.id("add-to-cart-sauce-labs-backpack");
	By bikeLightAddToCart = By.id("add-to-cart-sauce-labs-bike-light");
	By boltTShirtAddToCart = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
	By fleeceJacketAddToCart = By.id("add-to-cart-sauce-labs-fleece-jacket");
	By onsieAddToCart = By.id("add-to-cart-sauce-labs-onesie");
	By tshirtRedAddToCart = By.id("add-to-cart-test.allthethings()-t-shirt-(red)");
	
	By addToCart = By.id("add-to-cart");
	By remove = By.xpath("//button[text()='Remove']");
	By invPrice = By.className("inventory_details_price");
	
	public By continueShoppingButton = By.id("continue-shopping");
	public By shoppingCartBadge = By.className("shopping_cart_badge");	
	public By itemQuantityIndividual = By.xpath("//div[@data-test='item-quantity']");
	
	public By backToProductsButton = By.id("back-to-products");
	public By cartImage = By.className("shopping_cart_link");
	public By cartHeader = By.className("header_secondary_container");
	public By invCartPrice = By.className("inventory_item_price");
	public By checkoutButton = By.id("checkout");
	public By generatePDFButton = By.id("generate-pdf-order");
	public By firstNameField = By.id("first-name");
	public By lastNameField = By.id("last-name");
	public By postalCodeField = By.id("postal-code");
	public By continueButton = By.id("continue");
	public By cancelButton = By.id("cancel");
	public By itemTotalField = By.className("summary_subtotal_label");
	public By taxField = By.className("summary_tax_label");
	public By totalField = By.className("summary_total_label");
	public By finishButton = By.id("finish");
	public By title = By.className("title");
	public By completeHeader = By.className("complete-header");
	
	public HomePageLocators(WebDriver driver){
		this.driver = driver;
	}
	
	public String selectAnItem() {
		driver.findElement(bikeLightItem).click();
		driver.findElement(addToCart).click();
		return driver.findElement(invPrice).getText();
		
	}

	public String addToCartTwoItems() {
		driver.findElement(backpackAddToCart).click();
		driver.findElement(bikeLightAddToCart).click();
		String cartitems = driver.findElement(shoppingCartBadge).getText();
//		driver.findElement(cartImage).click();
		return cartitems;
		
	}
	public void enterUserAddress(String fn, String ln, String postalcode) {
		driver.findElement(firstNameField).sendKeys(fn);
		driver.findElement(lastNameField).sendKeys(ln);
		driver.findElement(postalCodeField).sendKeys(postalcode);
		
	}
	
	public String addAllItems() {
//		Add all the items
		driver.findElement(bikeLightAddToCart).click();
		driver.findElement(backpackAddToCart).click();
		driver.findElement(fleeceJacketAddToCart).click();
		driver.findElement(boltTShirtAddToCart).click();
		driver.findElement(tshirtRedAddToCart).click();
		driver.findElement(onsieAddToCart).click();
		String cartitems = driver.findElement(shoppingCartBadge).getText();
		return cartitems;
	}
	public void removeAllSelectedItems() {
//		Remove all items
		List<WebElement> listSelected = driver.findElements(remove);
		for (WebElement item:listSelected){
			item.click();
		}
		
	}
}
