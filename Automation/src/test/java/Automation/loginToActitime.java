package Automation;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginToActitime {

	public static void main(String[] args) throws IOException, InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/Commondata.property");
		Properties p=new Properties();
		p.load(fis);
		String URL = p.getProperty("url");
		driver.get(URL);
		String UN = p.getProperty("username");
		driver.findElement(By.id("username")).sendKeys(UN);
		
		String PW = p.getProperty("password");
		driver.findElement(By.name("pwd")).sendKeys(PW);
		
		driver.findElement(By.xpath("//div[.='Login ']")).click();
		Thread.sleep(3000);

		driver.findElement(By.id("logoutLink")).click();
		driver.close();
		
		
	}

}
