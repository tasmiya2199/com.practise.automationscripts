
package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class isSelected {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Check Box']")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("domain_a")).click();
		boolean value = driver.findElement(By.id("domain_a")).isSelected();
		if (value==true) {
			System.out.println("Check box is selected");
		} else {
			System.out.println("Check box is not selected");
		}
		driver.close();
	}

}
