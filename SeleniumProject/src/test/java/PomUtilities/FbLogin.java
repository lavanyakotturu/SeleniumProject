package PomUtilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import GenericUtilities.WebDriverUtilities;

public class FbLogin {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriverUtilities wutil=new WebDriverUtilities();
		
		//launch 
		wutil.launch();
		
		//maximize
		wutil.maximize();
		
		//navigate 
		wutil.navigateToAnApplication("https://www.facebook.com/");
		
		//identify un tf and pass the data
//		WebElement untf=wutil.driver.findElement(By.id("email"));
//		untf.sendKeys("selenium");
//		
//		Thread.sleep(3000);
//		wutil.refresh();
//		Thread.sleep(3000);
//		
//		untf.sendKeys("selenium");
		
		FBLoginPomPage fb=new FBLoginPomPage(wutil.driver);
		fb.getUntf().sendKeys("Selenium");
		
		wutil.refresh();
		Thread.sleep(1000);
		fb.getUntf().sendKeys("Java");
		fb.getPswdtf().sendKeys("abc123");
	//	fb.getLoginbtn().click();
		fb.getFrgtpswdlink();
		Thread.sleep(1000);
		
		//close the browser
		wutil.close();
		
		
	}
}
