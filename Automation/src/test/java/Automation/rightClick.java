package Automation;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class rightClick {

	public static void main(String[] args) throws InterruptedException, AWTException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.facebook.com/");
		WebElement address = driver.findElement(By.linkText("Forgotten password?"));
		Actions a=new Actions(driver);
		a.contextClick(address).perform();
		Thread.sleep(3000);
		Robot r = new Robot();
		//r.keyPress(KeyEvent.VK_T); // to open in new tab
		r.keyPress(KeyEvent.VK_W); // to open in new window
		
		Thread.sleep(3000);
		driver.quit();
		
	}

}
