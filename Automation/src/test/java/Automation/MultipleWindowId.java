package Automation;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowId {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[.='Popups']")).click();
		driver.findElement(By.xpath("//section[.='Browser Windows']")).click();
		driver.findElement(By.linkText("Multiple Windows")).click();
		driver.findElement(By.xpath("//button[.='Shop Now']")).click();
		Set<String> allwindid = driver.getWindowHandles();
		
		//When we want to print them one line after another we use foreach loop
		//for (String win : allwindid) {
			//System.out.println(win);
		//}
		 //for (String win : allwindid){
			// driver.switchTo().window(win);
			 //Thread.sleep(3000);
			
		//}Closing windows without quit method
		
		//System.out.println(allwindid);
				//It will print parent as well as child window id
				//Thread.sleep(5000);
				//driver.quit();
		
		//CLOSE CHILD BUT PARENT NOT CLOSE
		String pwin = driver.getWindowHandle();
		for (String win : allwindid)
		{
			if(!pwin.equals(win))
			{
				driver.switchTo().window(win);
				Thread.sleep(3000);
				driver.close();
			}
			
		}
		 
		 
			
		}
		
		
	}


