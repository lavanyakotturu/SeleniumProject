package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase2 {
		public static void main(String[] args) throws InterruptedException {
			//launch the browser
			WebDriver driver = new ChromeDriver();
			
			//maximize the window
			driver.manage().window().maximize();
				
			// navigate  to an apln
			driver.get("https://practicetestautomation.com/practice-test-login/");
			
			// identify username tf and pass the data
			driver.findElement(By.name("username")).sendKeys("incorrectUser");
			
			// identify password tf and pass the data
			driver.findElement(By.name("password")).sendKeys("Password123");
			
			// identify submit btn and click on it
			driver.findElement(By.id("submit")).click();
			
			// Verify error message is displayed
			 WebElement errorMsg = driver.findElement(By.id("error"));
		     System.out.println(errorMsg.getText());

		    // Verify error message text
		    String actualText = errorMsg.getText();
		        
		    System.out.println(actualText);	
		    Thread.sleep(3000);
			//close the browser
			driver.close();
			

		
	}
}
