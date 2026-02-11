package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase1 {
	public static void main(String[] args) throws InterruptedException {
		//launch the driver
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();		
		
		// navigate to an apln
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		// identify username tf and pass the data
		driver.findElement(By.name("username")).sendKeys("student");
		
		// identify password tf and pass the data
		driver.findElement(By.name("password")).sendKeys("Password123");
		
		// identify submit button and click on it
		driver.findElement(By.id("submit")).click();
		
		//  Verify new page URL contains practicetestautomation.com/logged-in-successfully/
		String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
		String actualURL = driver.getCurrentUrl();	 //	https://practicetestautomation.com/logged-in-successfully/
		System.out.println(actualURL.equals(expectedURL));
		Thread.sleep(2000);
		
		//  Verify new page contains expected text ('Congratulations' or 'successfully logged in')
		String expectedText = "Logged In Successfully";
		WebElement	actualText = driver.findElement(By.xpath("//h1[text()='Logged In Successfully']")); //Logged In Successfully
		System.out.println(actualText.equals(expectedText));
		Thread.sleep(2000);
		
		//  Verify button Log out is displayed on the new page
		System.out.println(driver.findElement(By.linkText("Log out")).isDisplayed());
		Thread.sleep(2000);

		//close the browser
		driver.close();
	}
}