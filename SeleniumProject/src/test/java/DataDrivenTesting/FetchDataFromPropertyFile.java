package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FetchDataFromPropertyFile {
	public static void main(String[] args) throws IOException {
		//convert physical file to java obj
		FileInputStream fis=new FileInputStream("./src/test/resources/Data.Properties");
				
		//Crate an object of property file
		Properties p = new Properties();
				
		//load the properties object
		p.load(fis);
		
		//fetch the data
		String data=p.getProperty("browser");
		System.out.println(data);
	}
}
