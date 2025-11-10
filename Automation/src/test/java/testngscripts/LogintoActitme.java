package testngscripts;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.ActiTime.GenericLibrary.Baseclass;

public class LogintoActitme extends Baseclass {

	@Test
	public void gotoTask()
	{
		driver.findElement(By.xpath("//div[.='Tasks']")).click();
	}
	
	
}
