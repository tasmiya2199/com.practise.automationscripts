package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class doubleClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[.='Button']")).click();
		driver.findElement(By.linkText("Double Click")).click();
		WebElement address = driver.findElement(By.id("btn_a"));
		Actions a=new Actions(driver);
		Thread.sleep(3000);
		a.doubleClick(address).perform();
		Thread.sleep(5000);
		driver.close();
	}

}
