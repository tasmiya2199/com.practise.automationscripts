package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linktext {

	public static void main(String[] args) throws InterruptedException {
		/*
		//PROGRAM FOR LINK TEXT,NOTE::
		WHEN YOU ARE USING LINK TEXT LOCATION MAKE SURE 
		//WEB INSPECTOR PAGE /A TAG IS PRESENT TO TAKE THE TEXT FROM LINK.
		WebDriver driver=new ChromeDriver();
	
		driver.manage().window().maximize();
		//driver.navigate().to("URL");
		driver.get("file:///C:/Users/rizwan/Desktop/SELENIUM/Demo.html");
		driver.findElement(By.linkText("Youtube")).click();
		Thread.sleep(5000);
		driver.close();
		// TODO Auto-generated method stub
   
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		driver.findElement(By.name("firstname")).sendKeys("Tasmiya");
		Thread.sleep(3000);
		driver.findElement(By.name("lastname")).sendKeys("Farheen");
		Thread.sleep(3000);
		driver.findElement(By.name("reg_email__")).sendKeys("9019971998");
		Thread.sleep(3000);
		driver.close();
		*/
		
		//Program for partial link text
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.partialLinkText("new")).click();
		Thread.sleep(3000);
		driver.close();
		
		
	}

}
