package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathaxes {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("Iphone16");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		String text = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (White, 128 GB)']/ancestor::a/descendant::div[@class='Nx9bqj _4b5DiR']")).getText();
		System.out.println(text);
		
		//For practise
		//driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Black, 128 GB)']/ancestor::a/descendant::div[@class='Nx9bqj _4b5DiR']")).click();
		
		
		Thread.sleep(5000);
		driver.quit();
	}
}
