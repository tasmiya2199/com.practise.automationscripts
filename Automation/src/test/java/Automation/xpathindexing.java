package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathindexing 
{
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		driver.findElement(By.cssSelector("input[placeholder='Search for products, brands and more']")).sendKeys("Tshirts");
		driver.findElement(By.xpath("//a[@class='desktop-submit']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//h3[contains(text(),'Flying Machine')][1]")).click();
		//driver.findElement(By.xpath("(//h3[@class='product-brand'])[1]")).click();
		Thread.sleep(10000);
		driver.close();
		
	}
}
