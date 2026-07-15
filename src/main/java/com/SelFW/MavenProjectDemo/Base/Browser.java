package com.SelFW.MavenProjectDemo.Base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.model.Media;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Browser {
	public static Properties prop = new Properties();
	public 	WebDriver driver;
	public static ExtentReports reports;
	@BeforeSuite
	public void initiateExtentReport() {
		String time = Instant.now().toString();
		ExtentSparkReporter reporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/Reports/ExtentReport_"+time.replace(".", "_").replace(":","_")+"1.html");
		reports = new ExtentReports();
		reports.attachReporter(reporter);
	}
	@AfterSuite
	public void stopExtentReport() {
		reports.flush();
	}
	@BeforeMethod
	public void launchBrowser() {
		try {
			
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/java/com/SelFW/MavenProjectDemo/Configurations/config.properties");
			prop.load(fis);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String browser = prop.getProperty("browser");
		System.out.println(browser);
		
		switch(browser.toLowerCase()) {
			case "chrome":
				Map<String, Object> prefs = new HashMap<>();
				prefs.put("profile.password_manager_leak_detection", false);
				prefs.put("credentials_enable_service", false);
				prefs.put("profile.password_manager_enabled", false);
				ChromeOptions options = new ChromeOptions();
		        options.setExperimentalOption("prefs", prefs);
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver(options);
				break;
			case "edge":
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
				break;
			case "firefox":
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
				break;
			default:
				throw new InvalidArgumentException("Invalid Browser " + browser);
		}
		driver.manage().window().maximize();
		driver.get(prop.getProperty("url"));
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(prop.getProperty("implicit_wait"))));
		
	}
	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}
	public List<WebElement> getWebElements(By locator) {
		return driver.findElements(locator);
	}
	public void click(By locator) {
		driver.findElement(locator).click();
	}
	public String getTextFromElement(By locator) {
		return driver.findElement(locator).getText();
	}
	public void sendKeys( By locator, String text) {
		driver.findElement(locator).sendKeys(text);
	}
	public Media getScreenshot() {
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		return MediaEntityBuilder.createScreenCaptureFromBase64String( ts.getScreenshotAs(OutputType.BASE64)).build();
		
	}
}
