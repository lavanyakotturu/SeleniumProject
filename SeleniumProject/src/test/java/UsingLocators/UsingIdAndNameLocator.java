package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import GenericUtilities.WebDriverUtilities;

public class UsingIdAndNameLocator {
	public static void main(String[] args) throws InterruptedException {
		WebDriverUtilities wutil=new WebDriverUtilities();
		//launch the browser
		wutil.launch();
		
		//maximize the window
		wutil.maximize();
		
		//navigate to an application
		wutil.navigateToAnApplication("https://www.facebook.com/");
		
		//identify username tf and pass the text
		WebElement username=wutil.driver.findElement(By.id("email"));
		username.sendKeys("selenium");
		
		//identify password tf and pass the text
		wutil.driver.findElement(By.id("pass")).sendKeys("abc123");

		//identify login btn and click on it 
		wutil.driver.findElement(By.name("login")).click();
		
		Thread.sleep(3000);
		
		//close the browser
		wutil.quit();
		
	}
}
