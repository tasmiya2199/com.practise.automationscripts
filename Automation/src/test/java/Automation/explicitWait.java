package Automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class explicitWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[text()='Dropdown']")));
		//wait.until(ExpectedConditions.titleContains("Text"));
		wait.until(ExpectedConditions.titleIs("DemoApps | Qspiders | Text Box"));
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
