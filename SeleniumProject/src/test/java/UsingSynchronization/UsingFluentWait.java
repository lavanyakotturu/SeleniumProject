package UsingSynchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;

public class UsingFluentWait {

	@Test
	public void fluentwaitUtilization() {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize 
		driver.manage().window().maximize();;
				
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				
		//navigate 
		driver.get("https://www.shoppersstack.com/");
		
		//Identify login button and click on it
		WebElement login=driver.findElement(By.id("loginBtn"));
		
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(10));
		wait.pollingEvery(Duration.ofSeconds(1));
		wait.ignoring(Exception.class);
		
		//wait until title is visible on the webpage
		wait.until(ExpectedConditions.titleContains("ShoppersStack1234"));//TimeOutException
		
		System.out.println("Title is visible on the webpage");
		wait.until(ExpectedConditions.visibilityOf(login));
		
		login.click();
		
		//closse the browser
		driver.quit();
		
	}
}
