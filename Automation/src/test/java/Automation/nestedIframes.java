package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class nestedIframes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[.='Frames']")).click();
		driver.findElement(By.xpath("//section[.='iframes']")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Nested iframe")).click();
		Thread.sleep(3000);
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys("Tasmiya");
		Thread.sleep(3000);
		driver.switchTo().parentFrame();
		driver.switchTo().parentFrame();
		driver.findElement(By.linkText("Multiple iframe")).click();
		driver.close();
		

	}

}
