package UsingLocators;

import org.openqa.selenium.By;

import GenericUtilities.WebDriverUtilities;

public class UsingXpathByContains {
	public static void main(String[] args) throws InterruptedException {
		WebDriverUtilities wutil = new WebDriverUtilities();
		
		//launch the browser
		wutil.launch();
		
		//maximize the window
		wutil.maximize();
		
		//navigate to appln
		wutil.navigateToAnApplication("https://www.instagram.com/");
		
		Thread.sleep(3000);
		
		//identify username tf using xpath by contains attribute
		wutil.driver.findElement(By.xpath("//input[contains(@aria-label,'Phone')]")).sendKeys("Selenium");
		
		//identify username tf using xpath by contains attribute
		wutil.driver.findElement(By.xpath("//input[contains(@type,'pass')]")).sendKeys("abc123");
		
		//identify login button using xpath by contains-text
		wutil.driver.findElement(By.xpath("//div[contains(text(),'Log')]")).click();
		
		Thread.sleep(2000);
		
		wutil.quit();
		
	}
}
