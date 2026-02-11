package UsingRelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingAboveAndBelowMethods {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an apln
		driver.get("https://www.facebook.com");
		
		//identify pswd tf and pass the data
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("abc123");
		
		//identify un tf and pass the data
		WebElement un=driver.findElement(RelativeLocator.with(By.tagName("input")).above(password));
		un.sendKeys("Selenium");
		
		//identify login button and click on it
		WebElement loginBtn=driver.findElement(RelativeLocator.with(By.tagName("button")).below(password));
	//	loginBtn.click();
		
		
		//identify forgot pswd link and click on it
		WebElement forgotPwdLink=driver.findElement(RelativeLocator.with(By.tagName("a")).below(loginBtn));
		forgotPwdLink.click();
		
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	
	}
}
