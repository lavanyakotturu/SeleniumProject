package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import GenericUtilities.WebDriverUtilities;

public class UsingLinkTextLocator {
	public static void main(String[] args) throws InterruptedException {
//		//launch the browser
//		WebDriver driver=new ChromeDriver();
//		
//		//maximize the window
//		driver.manage().window().maximize();
//		
//		//navigate to an application
//		driver.get("https://www.facebook.com/");
//		
//		//identify username tf using classname loacator
//		driver.findElement(By.id("email")).sendKeys("selenium");
//				
//		//identify pswd tf using classname locator
//		driver.findElement(By.id("pass")).sendKeys("abc123");
//				
//		//identify login button using linkText and click on it
//	//	driver.findElement(By.linkText("Forgotten password?")).click();
//		
//		//identify login button using partialLinkText and click on it
//		driver.findElement(By.partialLinkText("Forgot")).click();;
//		
//
//		Thread.sleep(3000);
//		driver.quit();
	
		
//using webdriver utilitites
		
		//launch the browser
		WebDriverUtilities wutil=new WebDriverUtilities();
		//launch the browser
		wutil.launch();
		
		//maximize the window
		wutil.maximize();
		
		//navigate to an application
		wutil.navigateToAnApplication("https://www.facebook.com/");
		
		//identify forgot password link using linkText locator and click on it
	//	wutil.driver.findElement(By.linkText("Forgotten password?")).click();
		
		//identify forgot password link using partialLinkText locator and click on it
		wutil.driver.findElement(By.partialLinkText("?")).click();

		
		Thread.sleep(3000);
		wutil.quit();
	}
}
