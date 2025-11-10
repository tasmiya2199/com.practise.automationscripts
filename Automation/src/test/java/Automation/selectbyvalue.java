package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class selectbyvalue {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.className("text-white")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(5000);
		
		WebElement country = driver.findElement(By.id("select3"));
		Select cou=new Select(country);
		cou.selectByValue("India");
		Thread.sleep(3000);
		
		WebElement state = driver.findElement(By.id("select5"));
		Select s=new Select(state);
		s.selectByVisibleText("Karnataka");
		Thread.sleep(3000);
		
		//WebElement city = driver.findElement(By.xpath("")
		WebElement city = driver.findElement(By.xpath("(//select[@class='border-0 px-3 py-3 placeholder-blueGray-300 text-blueGray-600 bg-white rounded text-sm shadow focus:outline-none focus:ring w-full ease-linear transition-all duration-150'])[3]"));
		Select c=new Select(city);
		c.selectByValue("Bangalore Urban");
		Thread.sleep(3000);
	
		driver.close();
	}

}
