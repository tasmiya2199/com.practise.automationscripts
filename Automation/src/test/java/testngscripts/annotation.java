package testngscripts;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class annotation {
	
	@BeforeSuite
	public void databaseconnection()
	{
		Reporter.log("Database connected",true);
	}
	@BeforeTest
	public void launchBrowser()
	{
		Reporter.log("Browser launched",true);
	}
	@BeforeMethod
	public void login()
	{
		Reporter.log("logged in",true);
	}
	@Test
	public void create()
	{
		Reporter.log("customer created",true);
	}
	@AfterMethod
	public void logout()
	{
		Reporter.log("logged out");
	}

	@Test
	public void delete()
	{
		Reporter.log("deleted customer",true);
	}
	
	@AfterTest
	public void closeBrowser()
	{
		Reporter.log("close browser",true);
	}
	@AfterSuite
	public void databaseconnectionclose()
	{
		Reporter.log("database connection close", true);
	}
}
