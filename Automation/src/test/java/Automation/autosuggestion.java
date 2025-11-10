package Automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggestion {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("iphone17");
		Thread.sleep(3000);
		List<WebElement> autosugg = driver.findElements(By.xpath("//li[@class='_3D0G9a']"));
		int count =autosugg.size();
		for (int i = 0; i < count ; i++) {
			String sugg = autosugg.get(i).getText();
			System.out.println(i+1 +"==>" +sugg);
			Thread.sleep(3000);
			driver.close();
		 
			
		}
		
	}

}
