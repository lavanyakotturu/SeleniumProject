package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import GenericUtilities.WebDriverUtilities;
import PomUtilities.DemoAppsLoginPomPage;
import PomUtilities.DemoAppsPomPage;

public class DemoApps {
	public static void main(String[] args) throws IOException, InterruptedException {
		//convert physical file to java obj
		FileInputStream fis=new FileInputStream("./src/test/resources/DemoApps.properties");
				
		//Crate an object of property file
		Properties p = new Properties();
								
		//load the properties object
		p.load(fis);
						
		//fetch the data
		String url=p.getProperty("url");
		String name=p.getProperty("name");
		String emailid=p.getProperty("emailid");
		String password=p.getProperty("password");		
		
		WebDriverUtilities wutil = new WebDriverUtilities();
		
		//launch
		wutil.launch();
		
		//maximize
		wutil.maximize();
		
		
		//navigate to an apln
		wutil.navigateToAnApplication(url);
		
		Thread.sleep(10000);
		
		DemoAppsPomPage demo = new DemoAppsPomPage(wutil.driver);
		
		demo.getNametf().sendKeys(name);
		demo.getEmailidtf().sendKeys(emailid);
		demo.getPswdtf().sendKeys(password);
		demo.getRegisterbtn().click();
		
		Thread.sleep(10000);

		DemoAppsLoginPomPage demo1 = new DemoAppsLoginPomPage(wutil.driver);
		demo1.getEmailid().sendKeys(emailid);
		demo1.getPswdtf().sendKeys(password);
		demo1.getLoginbtn().click();
		Thread.sleep(10000);

		wutil.quit();
				
	}
}
