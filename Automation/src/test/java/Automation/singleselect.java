package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class singleselect {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		Thread.sleep(3000);
		WebElement monthadd = driver.findElement(By.id("month"));
		Select s=new Select(monthadd);
		s.selectByIndex(5);
		
		WebElement dayele = driver.findElement(By.id("day"));
		Select d=new Select(dayele);
		//d.selectByIndex(14);
		d.selectByVisibleText("13");
		
		
		
		WebElement yearele = driver.findElement(By.id("year"));
		Select y=new Select(yearele);
		//y.selectByIndex(2);
		y.selectByValue("1969");
		Thread.sleep(3000);
		driver.close();
		
	}

}

