package DatadrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Methods
{
	public String readDataFromProperty(String key) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/Commondata.property");
		Properties p=new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;	
	}
	public String readDataFromExcel(String sheet,int row, int cell) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		 String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		 return data;
	}
	public double readDataFromExcelForNumeric(String sheet,int row, int cell) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		 double data = wb.getSheet(sheet).getRow(row).getCell(cell).getNumericCellValue();
		 return data;
	}
	public static void main(String[] args) throws IOException 
	{
		Methods m=new Methods();
		String url = m.readDataFromProperty("url");
		String un = m.readDataFromProperty("username");
		String pw = m.readDataFromProperty("password");
		System.out.println(url);
		System.out.println(un);
		System.out.println(pw);
		
	}
}
