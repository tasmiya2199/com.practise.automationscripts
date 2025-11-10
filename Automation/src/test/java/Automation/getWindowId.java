package Automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getWindowId {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String windid = driver.getWindowHandle();
		System.out.println(windid);
		Thread.sleep(3000);
		driver.quit();
		
		
	}

}
