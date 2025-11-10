package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getSize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		int s=driver.findElement(By.xpath("//img[@class='fb_logo _8ilh img']")).getSize().getHeight();
		System.out.println(s);
		driver.close();
	}

}
