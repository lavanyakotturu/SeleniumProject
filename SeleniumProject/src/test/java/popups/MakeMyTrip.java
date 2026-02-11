package popups;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class MakeMyTrip {
	@Test
	public void trip() throws InterruptedException {
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--disable-notifications");
		opt.addArguments("--disable-geolocation");
		// launch the browser
		WebDriver driver = new ChromeDriver();
		
		// maximize the window
		driver.manage().window().maximize();
		
		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// naviagte to application
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		driver.findElement(By.xpath("//img[@alt='minimize']")).click();
		driver.findElement(By.xpath("//body[@class='desktop in']")).click();
		Thread.sleep(2000);
		
		// identify the from button and click on it
		driver.findElement(By.xpath("//span[text()='From']")).click();
		Thread.sleep(2000);
		
		// identify the from text filed and pass the text
		driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys("Hyd");
		Thread.sleep(2000);
		
		// identify all autosuggestions
		WebElement sugg = driver.findElement(By.xpath("//span[text()='Hyderabad, India'][1]"));
		sugg.click();
		
		// identify the to and click on it
		driver.findElement(By.xpath("//span[text()='To']")).click();
		Thread.sleep(2000);
		
		// idenrify the to text filed and pass the text
		driver.findElement(By.xpath("//input[@autocomplete='off']")).sendKeys("Go");
		Thread.sleep(2000);
		
		// identify the suggestions
		driver.findElement(By.xpath("//span[text()='Goa - Dabolim Airport, India']")).click();
		Thread.sleep(2000);
		
		 //identify the forward arrow and click on it
		 driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
		 Thread.sleep(2000);
		 
		// identify the departure date and click on it
		driver.findElement(By.xpath("//div[text()='February 2026']/../../descendant::p[text()='14']")).click();
		Thread.sleep(2000);
		
		// close the browser
		driver.quit();

	}

}
