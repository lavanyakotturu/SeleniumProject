package Actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class HandlingScrollBar {
	@Test
	public void demo() throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implict wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an apln
		driver.get("https://www.shaadi.com/");
		
		Thread.sleep(3000);
		
		//scroll the webpage using coordinates
		Actions act=new Actions(driver);
		act.scrollByAmount(0, 7000).perform();
		
		Thread.sleep(3000);
		
		//scroll the webpage using webelement
		WebElement sitemap=driver.findElement(By.linkText("Site Map"));
		act.scrollToElement(sitemap).perform();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}
}
