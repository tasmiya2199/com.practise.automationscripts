package Automation;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		@Nullable
		//String value = driver.findElement(By.xpath("//img[@alt='Facebook']")).getCssValue("height");
		
		String value = driver.findElement(By.xpath("//img[@alt='Facebook']")).getAttribute("src");
		
		System.out.println(value);
		Thread.sleep(3000);
		driver.close();

	}

}
