package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[.='Mouse Actions']")).click();
		driver.findElement(By.xpath("//section[.='Drag & Drop']")).click();
		driver.findElement(By.linkText("Drag Position")).click();
		WebElement src = driver.findElement(By.xpath("//div[.='Mobile Charger']"));
		WebElement src1 = driver.findElement(By.xpath("//div[.='Laptop Charger']"));
		WebElement src2 = driver.findElement(By.xpath("//div[.='Mobile Cover']"));
		WebElement src3 = driver.findElement(By.xpath("//div[.='Laptop Cover']"));
		
		WebElement dest = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
		WebElement dest1 = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));

		Actions a=new Actions(driver);
		a.dragAndDrop(src, dest).perform();
		Thread.sleep(5000);
		a.dragAndDrop(src1, dest1).perform();
		Thread.sleep(5000);
		a.dragAndDrop(src2, dest).perform();
		Thread.sleep(5000);
		a.dragAndDrop(src3, dest1).perform();
		Thread.sleep(5000);
	
		//Thread.sleep(5000);
		driver.close();
	}

}
