package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingClassNameLocator {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();

		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.facebook.com/");
		
		//identify username tf using classname loacator
		driver.findElement(By.className("inputtext")).sendKeys("selenium");
		
		//identify pswd tf using classname locator
		driver.findElement(By.className("_9npi")).sendKeys("abc123");
		
		//identify login button and click on it
		driver.findElement(By.className("_4jy0")).click();

		Thread.sleep(3000);
		driver.quit();
	}
}
