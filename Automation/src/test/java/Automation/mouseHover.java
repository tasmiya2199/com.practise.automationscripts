package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouseHover {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.vtiger.com/");
		WebElement address = driver.findElement(By.id("companyDropdown"));
		Thread.sleep(5000);
		Actions a=new Actions(driver);
		a.moveToElement(address).perform();
		driver.findElement(By.linkText("Contact Us")).click();
		String text = driver.findElement(By.xpath("//p[contains(.,'+91 9243602352')]")).getText();
		System.out.println(text);
		driver.close();
	}
	

}
