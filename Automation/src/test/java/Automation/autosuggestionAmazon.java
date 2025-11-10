package Automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggestionAmazon {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(3000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone 17");
		Thread.sleep(3000);
		List<WebElement> autosugg = driver.findElements(By.xpath("//div[@role='row']"));
		int count = autosugg.size();
		for (int i = 0; i < count; i++) {
			String sugg = autosugg.get(i).getText();
			System.out.println(i+1 +"== "+sugg);
		//in other cases we can initialise i to 1 and printing statement can be like s.o.p(i +"==>" +sugg)
		}
		Thread.sleep(3000);
		driver.close();
		
	}

}
