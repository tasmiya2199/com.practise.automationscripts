package DatadrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel 
{

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/Testdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("ProjectData");
		/*Row ro = sh.getRow(1);
		Cell ce = ro.getCell(1);
		String data = ce.getStringCellValue();	To get string value
		System.out.println(data);*/
		
		
		Row ro = sh.getRow(5);
		Cell ce = ro.getCell(0);
		double data = ce.getNumericCellValue();
		System.out.println(data);
	}

}
