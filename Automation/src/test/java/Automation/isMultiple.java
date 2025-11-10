package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class isMultiple {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Multi Select")).click();
		Thread.sleep(3000);
		WebElement element = driver.findElement(By.id("select-multiple-native"));
		Select s=new Select(element);
		boolean output = s.isMultiple();
		if (output==true) {

			System.out.println("is Multiselect dropdown");
			
		} else {
			System.out.println("is not Multiselect dropdown");

		}
		Thread.sleep(3000);
		driver.close();
	}
	
	

}
