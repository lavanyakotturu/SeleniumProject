package Actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class HandlingClickandHold {
	@Test
	public void clickAndHold_Action() throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//implicitwait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an apln
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		
		Actions act = new Actions(driver);
		
		//identify element and click hold
		WebElement circle=driver.findElement(By.id("mainBlock"));
		act.clickAndHold(circle).perform();
		Thread.sleep(3000);
		
		//release the element
		act.release(circle).perform();
		Thread.sleep(2000);
		
		//close the browser
		driver.quit();
		
	}
}
