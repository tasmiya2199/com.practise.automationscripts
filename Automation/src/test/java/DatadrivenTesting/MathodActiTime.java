package DatadrivenTesting;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MathodActiTime {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Methods m=new Methods();
		String url = m.readDataFromProperty("url");
		driver.get(url);
		
		String UN = m.readDataFromProperty("username");
		driver.findElement(By.id("username")).sendKeys(UN);
		
		String PW = m.readDataFromProperty("password");
		driver.findElement(By.name("pwd")).sendKeys(PW);
		
		driver.findElement(By.xpath("//div[.='Login ']")).click();
		Thread.sleep(3000);

		driver.findElement(By.id("logoutLink")).click();
		driver.close();
	}

}

