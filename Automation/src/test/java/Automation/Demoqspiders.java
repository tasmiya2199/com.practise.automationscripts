package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demoqspiders {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stu
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(3000);
		driver.findElement(By.className("text-white")).click();
		Thread.sleep(3000);
		driver.findElement(By.name("name")).sendKeys("Tasmiya");
		Thread.sleep(3000);
		driver.findElement(By.name("email")).sendKeys("tas@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.name("password")).sendKeys("qspiders");
		Thread.sleep(3000);
		driver.close();
		
		//get method waits for page to be loaded and then perform operations 
		// However navigate method doesnt wait for complete page to load and start performing operation
	}

}
