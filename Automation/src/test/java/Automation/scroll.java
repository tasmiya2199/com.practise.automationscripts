package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class scroll {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.bbc.com/");
		JavascriptExecutor j=(JavascriptExecutor) driver; //Type casting
		Thread.sleep(3000);
		/*
		j.executeScript("window.scrollTo(0,document.body.scrollHeight)"); To move to end of the page
		Thread.sleep(3000);
		
		j.executeScript("window.scrollTo(0,0)");  To move to beginning of page
		Thread.sleep(3000);
		*/
		
		
	 	int yaxis = driver.findElement(By.xpath("(//a[@data-testid='external-anchor']/child::h2[text()='Culture'])[1]")).getLocation().getY();
		j.executeScript("window.scrollBy(0,"+yaxis+")");
		
		
		//j.executeScript("window.scrollBy(0,2000)");
		//Thread.sleep(3000);
		//j.executeScript("window.scrollBy(0,-2000)");
		Thread.sleep(15000);
		driver.close();
	}

}
