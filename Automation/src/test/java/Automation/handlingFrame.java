package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class handlingFrame {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[.='Frames']")).click();
		driver.findElement(By.xpath("//section[.='iframes']")).click();
		Thread.sleep(3000);
		driver.switchTo().frame(0);
		driver.findElement(By.id("username")).sendKeys("Tasmiya");
		
		Thread.sleep(3000);
		driver.findElement(By.id("password")).sendKeys("1234");
		//driver.switchTo().parentFrame();
		
		Thread.sleep(3000);
		driver.close();
	}

}
