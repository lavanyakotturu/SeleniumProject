package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class FetchMultipleDataFromExcel {
	@Test
	public void fetchAllData() throws EncryptedDocumentException, IOException {
		//convert physical file to java object
		FileInputStream fis=new FileInputStream("C:\\Users\\Lavanya\\OneDrive\\Desktop\\SelData.xlsx");
		
		//fetch the workbook
		Workbook wb=WorkbookFactory.create(fis);
		
		//fetch the sheet
		Sheet sh=wb.getSheet("Sheet1");
		
		for(int i=0;i<=sh.getLastRowNum();i++) {
			for (int j = 0; j < sh.getRow(i).getLastCellNum(); j++) {
				String data=sh.getRow(i).getCell(j).toString();
				System.out.println(data+" ");
			}
			System.out.println(" ");
		}
		
		//close the excel
		wb.close();
	}
}
