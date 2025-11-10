package Automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElements
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		List<WebElement> alllinks = driver.findElements(By.xpath("//a"));
		int count=alllinks.size();//to get the no of links in the webpage
		for (int i = 0; i < count ; i++) 
		{
			String link=alllinks.get(i).getText();
			System.out.println(link);
		}
		Thread.sleep(300);
		driver.close();

	}
	

}
