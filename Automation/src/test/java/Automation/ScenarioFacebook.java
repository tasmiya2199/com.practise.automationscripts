package Automation;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScenarioFacebook {

	public static void main(String[] args) throws InterruptedException, AWTException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		WebElement address = driver.findElement(By.linkText("Forgotten password?"));
		Actions a=new Actions(driver);
		a.contextClick(address).perform();
		
		Robot r =new Robot();
		r.keyPress(KeyEvent.VK_T);
		
		Set<String> allwindid = driver.getWindowHandles();
		Iterator<String> itr = allwindid.iterator();
		String pwin = itr.next();
		String cwin = itr.next();
		driver.switchTo().window(cwin);
		Thread.sleep(3000);
		
		driver.findElement(By.id("identify_email")).sendKeys("tasmiya2199");
		driver.findElement(By.id("did_submit")).click();
		Thread.sleep(5000);
		
		driver.switchTo().window(pwin);
		Thread.sleep(3000);
		driver.quit();
	}

}
