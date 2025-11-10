package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		Thread.sleep(3000);
		////input[@name='search_query']
		driver.findElement(By.name("search_query")).sendKeys("Raatan lambiyan");
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("button[title='Search']")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Raataan Lambiyan - Lyric Video | Shershaah | Sidharth, Kiara | Tanishk B. | Jubin | Asees")).click();
		Thread.sleep(10000);
		driver.close();
		

	}

}
