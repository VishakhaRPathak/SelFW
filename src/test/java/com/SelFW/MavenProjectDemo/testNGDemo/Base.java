package com.SelFW.MavenProjectDemo.testNGDemo;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class Base {
	@BeforeMethod
	public void launchBrowser() {
		System.out.println("Opening browser");
	}
	@AfterMethod
	public void closeBrowser() {
		System.out.println("close browser");
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("Before class");
	}
	@AfterClass
	public void afterClass() {
		System.out.println("After class");
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("Before test");
	}
	@AfterTest
	public void afterTest() {
		System.out.println("After test");
	}
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Before suite --- reporting started");
	}
	@AfterSuite
	public void afterSuite() {
		System.out.println("After suite--reporting stopped");
	}

}
