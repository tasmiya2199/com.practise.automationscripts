package Automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class getOptions {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
	Thread.sleep(3000);                                                                 
	driver.findElement(By.linkText("Multi Select")).click();
	Thread.sleep(3000);
	WebElement element = driver.findElement(By.id("select-multiple-native"));
	Select s=new Select(element);
	List<WebElement> alloptions = s.getOptions();	
	int count = alloptions.size();
	for (int i = 0; i < count; i++) {
		String options = alloptions.get(i).getText();
		System.out.println(options);
		
	}
	Thread.sleep(3000);
	driver.close();
	}

}
