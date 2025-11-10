package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class disabled {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//li[text()='Disabled']")).click();
		Thread.sleep(3000);
		WebElement element = driver.findElement(By.id("name"));
		JavascriptExecutor j=(JavascriptExecutor) driver;
		//j.executeScript("arguments[0].value='Tasmiya'",element);
		j.executeScript("document.getElementById(\"name\").value='Tasmiya Sam'", element);
		
		//document.getElementById("name").value='Tasmiya'  In console
		//document.getElementById("name").value='' To remove values from disabled box
	
		Thread.sleep(3000);
		driver.close();
		

	}

}
