package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteBackDataFromPopertyFile {
	public static void main(String[] args) throws IOException {
		
		//convert physical file to java obj
		FileInputStream fis=new FileInputStream("./src/test/resources/Data.Properties");
		
		//Crate an object of property file
		Properties p = new Properties();
		
		//load the properties object
		p.load(fis);
		
		//update  data to properties objc
		p.put("Testing", "java sel");
		
		//convert properties obj to physical file and save it
		FileOutputStream fos=new FileOutputStream("./src/test/resources/Data.Properties");
		p.store(fos, "Updated");
	}
}
