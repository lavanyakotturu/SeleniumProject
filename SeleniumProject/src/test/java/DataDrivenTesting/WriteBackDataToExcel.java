package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class WriteBackDataToExcel {
	@Test
	public void writeBackData() throws EncryptedDocumentException, IOException {
		//convert physical file to java obj
		FileInputStream fis=new FileInputStream("./src/test/resources/SelData.xlsx");
		
		//Fetch the workbook
		Workbook wb = WorkbookFactory.create(fis);
		
		//fetch the sheet
		Sheet sh = wb.getSheet("Sheet1");
		
		//fetch the row
		Row r = sh.getRow(2);
		
		//create the row
		Row nr = sh.createRow(7);
		
		//create the cell
		Cell c=r.createCell(3);
		Cell nc=nr.createCell(3);
		
		//write the data
		c.setCellValue("selenium");
		nc.setCellValue("Testing");
		
		FileOutputStream fos=new FileOutputStream("./src/test/resources/SelData.xlsx");
		wb.write(fos);
		
		//close the excel
		wb.close();
	}
}
