package DatadrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class createProjectInActitime {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Methods m=new Methods();
		String URL = m.readDataFromProperty("url");
		driver.get(URL);
		
		String UN = m.readDataFromProperty("username");
		driver.findElement(By.id("username")).sendKeys(UN);
		
		String PW = m.readDataFromProperty("password");
		driver.findElement(By.name("pwd")).sendKeys(PW);
		
		driver.findElement(By.xpath("//div[.='Login ']")).click();
		driver.findElement(By.xpath("//div[.='Tasks']")).click();
		driver.findElement(By.xpath("//div[@class='addNewButton']")).click();
		driver.findElement(By.xpath("//div[.='New Project']")).click();
		
		/*FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/Testdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String name = wb.getSheet("ProjectData").getRow(1).getCell(1).getStringCellValue();*/
		
		String name = m.readDataFromExcel("ProjectData", 1, 1);
		driver.findElement(By.xpath("//input[@class='projectNameField inputFieldWithPlaceholder inputNameField']")).sendKeys(name);
		
		//String desc = wb.getSheet("ProjectData").getRow(1).getCell(2).getStringCellValue();
		String desc = m.readDataFromExcel("ProjectData", 1, 2);
		driver.findElement(By.xpath("//textarea[@placeholder='Add Project Description']")).sendKeys(desc);
		
		driver.findElement(By.xpath("//div[@class='emptySelection']")).click();
		driver.findElement(By.xpath("(//div[.='Big Bang Company'])[7]")).click();
		
		driver.findElement(By.xpath("//div[.='Create Project']")).click();
		Thread.sleep(5000);
		driver.close();
		
	}

}
