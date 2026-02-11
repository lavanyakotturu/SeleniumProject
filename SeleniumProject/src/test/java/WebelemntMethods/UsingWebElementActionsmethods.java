package WebelemntMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import PomUtilities.DemoWebShopPomPage;

public class UsingWebElementActionsmethods {
	public static void main(String[] args) throws InterruptedException {
		
	//launch 
	WebDriver driver=new ChromeDriver();
	
	//maximize
	driver.manage().window().maximize();
	
	//navigate
	driver.get("https://demowebshop.tricentis.com/");
	
	//create an object for pom utilities
	DemoWebShopPomPage dws = new DemoWebShopPomPage(driver);
	
	//identify tf an pass the text
	WebElement tf=dws.getsearchTf();
	tf.sendKeys("Computers");
	Thread.sleep(3000);

	//clear text
	tf.clear();
	
	//again pass text
	tf.sendKeys("Mobile");
	Thread.sleep(3000);

	//click on search btn
	WebElement searchbtn=dws.getSearchbtn();
	searchbtn.submit();
	
	//identify check box and check it
	dws.getCheckBox().click();
	
	Thread.sleep(3000);
	//close the browser
	
	driver.quit();
	}
}
