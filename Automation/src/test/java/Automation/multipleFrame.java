package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class multipleFrame {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[.='Frames']")).click();
		driver.findElement(By.xpath("//section[.='iframes']")).click();
		driver.findElement(By.linkText("Multiple iframe")).click();
		Thread.sleep(3000);
		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys("tasmiya@gmail");
		
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		driver.findElement(By.id("username")).sendKeys("tasmiya2199");
		Thread.sleep(3000);
		driver.switchTo().parentFrame();
		driver.close();
		
	}

}
