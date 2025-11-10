package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class relxpath {

	public static void main(String[] args) throws InterruptedException 
	{ 
		//"button[@type='submit']" xpath 
		//"button[@type='submit'and @aria-label=''Search for Products, Brands and More'']"
		
		//Script to write XPATH by attribute 
		
		/*WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		driver.findElement(By.name("q")).sendKeys("Iphone16");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		driver.close();
		*/
		
		//Script to write Xpath by text function
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		driver.findElement(By.name("q")).sendKeys("Iphone16");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 256 GB)']")).click();
		Thread.sleep(3000);
		driver.quit();
	}

}
