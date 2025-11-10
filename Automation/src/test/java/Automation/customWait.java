package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class customWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		int j=0;
		while( j < 500)
		{
			try
			{
				driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
				break;
			} catch(Exception e)
			{
				j++;
			}
			int k=0;
			while(k<250)
			{
				try
				{
					driver.findElement(By.linkText("Multi Select")).click();
					break;
				}catch(Exception e)
				{
					k++;
				}
			}
		}
		WebElement ele = driver.findElement(By.id("select-multiple-native"));
		Select s=new Select(ele);
		boolean output = s.isMultiple();
		if (output==true) {

			System.out.println("is Multiselect dropdown");
			
		} else {
			System.out.println("is not Multiselect dropdown");

		}
		driver.close();
	}

}
