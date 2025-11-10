package com.ActiTime.GenericLibrary;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class Baseclass {
	public static WebDriver driver;
	@BeforeSuite
	public void databaseConnection()
	{
		Reporter.log("Database connected ",true);
	}
	
	@BeforeTest
	public void launchBrowser()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://online.actitime.com/sm1");
		Reporter.log("Browser launched ",true);
		
	}
	
	@BeforeMethod
	public void loginToActitime()
	{
		driver.findElement(By.id("username")).sendKeys("datadriven@yopmail.com");
		driver.findElement(By.name("pwd")).sendKeys("jbNDVGyn");
		driver.findElement(By.xpath("//div[.='Login ']")).click();
		Reporter.log("Login successfull",true);
		
	}
	
	
	@AfterMethod
	public void logoutfromActitime()
	{
		driver.findElement(By.id("logoutLink")).click();
		Reporter.log("Logout successfull",true);
	}
	
	@AfterTest
	public void closeBrowser()
	{
		driver.close();
		Reporter.log("Browser closed ",true);
	}
	
	@AfterSuite
	public void databaseDisConnection()
	{
		Reporter.log("Database disconnected ",true);
	}
}
