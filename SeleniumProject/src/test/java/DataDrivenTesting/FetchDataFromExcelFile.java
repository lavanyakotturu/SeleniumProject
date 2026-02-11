package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class FetchDataFromExcelFile {
	@Test
	public void fetchData() throws EncryptedDocumentException, IOException {
		// convert physical file to java obj
		FileInputStream fis = new FileInputStream("./src/test/resources/SelData.xlsx");

		// Fetch the workbook
		Workbook wb = WorkbookFactory.create(fis);

		// fetch the sheet
		Sheet sh = wb.getSheet("Sheet1");

		// fetch the row
		Row r = sh.getRow(1);
		
		//fetch the cell
		Cell c = r.getCell(0);
		Cell pc = r.getCell(1);
		
		//fetch the data
		String name=c.getStringCellValue();
		System.out.println(name);
		
		double price=pc.getNumericCellValue();
		System.out.println(price);
		
		String data=sh.getRow(2).getCell(1).toString();
		System.out.println(data);
		
		//close the excel
		wb.close();
	}	
}
