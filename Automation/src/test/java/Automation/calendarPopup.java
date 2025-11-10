package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class calendarPopup 
{
	public static void main(String[] args) throws InterruptedException
	{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://www.careinsurance.com/rhicl/proposalcp/renew/index-care");
	driver.findElement(By.id("policynumber")).sendKeys("12345");
	driver.findElement(By.id("dob")).click();
	
	WebElement year = driver.findElement(By.xpath("//select[@aria-label='Select year']"));
	Select s=new Select(year);
	s.selectByValue("2023");
	
	WebElement month = driver.findElement(By.xpath("//select[@aria-label='Select month']"));
	Select s1=new Select(month);
	s1.selectByValue("2");
	
	driver.findElement(By.linkText("16")).click();
	
	driver.findElement(By.id("alternative_number")).sendKeys("90893838993");
	Thread.sleep(5000);
	
	driver.close();
	
	}

}
