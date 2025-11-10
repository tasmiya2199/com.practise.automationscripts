package Automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class implicitwait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
                                                             
		driver.findElement(By.linkText("Multi Select")).click();
		
		WebElement element = driver.findElement(By.id("select-multiple-native"));
		Select s=new Select(element);
		List<WebElement> alloptions = s.getOptions();	
		int count = alloptions.size();
		for (int i = 0; i < count; i++) {
			String options = alloptions.get(i).getText();
			System.out.println(options);
			
		}
		
		driver.close();

	}

}
