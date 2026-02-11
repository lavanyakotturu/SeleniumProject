package assertions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;
import org.testng.annotations.Test;

public class UsingSoftAssert {
	@Test
	public void softAssert() {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an apln
		driver.get("https://www.flipkart.com/");
		
		//validate the webpage
		 String ele = driver.findElement(By.xpath("//div[text()='Fashion ']")).getText();
		
		 
	}
}
