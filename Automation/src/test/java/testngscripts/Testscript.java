package testngscripts;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.ActiTime.GenericLibrary.Baseclass;
import com.ActiTime.GenericLibrary.ListenerImplementation;

@Listeners(ListenerImplementation.class)

public class Testscript extends Baseclass {
	
	
	
	@Test
	public void clickOntask()
	{
		//driver.findElement(By.xpath("//div[.='Tasks']")).click(); [passing scenario]
		driver.findElement(By.xpath("//div[.='Task']")).click(); //failing scenario
		Reporter.log("Clicked on tasks ",true);
	}
	@Test
	public void clickOnReports()
	{
		//driver.findElement(By.xpath("//div[.='Reports']")).click();  [passing scenario]
		driver.findElement(By.xpath("//div[.='Report']")).click();  //failing scenario
		Reporter.log("Clicked on reports ",true);
	}
	

}
