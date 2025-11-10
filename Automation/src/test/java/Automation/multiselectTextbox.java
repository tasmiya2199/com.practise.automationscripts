package Automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class multiselectTextbox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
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
		
		
		s.selectByVisibleText("John Hardy Women's L...");
		s.selectByValue("Mens Cotton Jacket");
		s.selectByContainsVisibleText("Solid");
		s.selectByIndex(1);
		Thread.sleep(3000);
		
		
		
		List<WebElement> alloption = s.getAllSelectedOptions();
		int count=alloption.size();
		for (int i = 0; i < count; i++) {
			String option = alloption.get(i).getText();		
			System.out.println(option);
		}
		//String option = s.getFirstSelectedOption().getText();
		//System.out.println(option);
		
		//Thread.sleep(5000);
		//get(i) get first address
		//s.deselectByIndex(1);
		//s.deselectByValue("Mens Cotton Jacket");
		//s.deselectByVisibleText("John Hardy Women's L...");
		//s.deSelectByContainsVisibleText("Solid");
		//s.deselectAll();
		//driver.findElement(By.xpath("//button[text()='Add']")).click();
		//Thread.sleep(6000);
		driver.close();
		
		
	}

}
