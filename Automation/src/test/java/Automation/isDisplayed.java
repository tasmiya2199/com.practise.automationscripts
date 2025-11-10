package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class isDisplayed {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//(//img[@class='image-image undefined image-hand'])[1]
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		boolean output = driver.findElement(By.xpath("(//img[@class='image-image undefined image-hand'])[1]")).isDisplayed();
		if (output== true) {
			System.out.println("Image is displayed");
			
		} else {
			System.out.println("Image is not displayed");

		}
		Thread.sleep(3000);
		driver.close();
	}

}
