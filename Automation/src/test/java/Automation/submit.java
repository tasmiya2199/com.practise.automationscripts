package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class submit 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Submit Click")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("sat_a")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[text()='Submit']")).submit();
		Thread.sleep(3000);
		driver.close();
	}

}
