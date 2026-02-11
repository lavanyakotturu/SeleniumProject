package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase3 {
	public static void main(String[] args) throws InterruptedException {
		//launch the driver
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
				
		// navigate to an apln
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		// Type username incorrectUser into Username field
		driver.findElement(By.name("username")).sendKeys("student");
		
		// Type password Password123 into Password field
		driver.findElement(By.name("password")).sendKeys("incorrectPassword123");
		
		// Push Submit button
		driver.findElement(By.id("submit")).click();
		
		// Verify error message is displayed
		// Verify error message text is Your username is invalid!
	    WebElement actualText = driver.findElement(By.id("error"));
	    System.out.println(actualText.getText());	

		//close the browser
		driver.close();
		

	}
}
