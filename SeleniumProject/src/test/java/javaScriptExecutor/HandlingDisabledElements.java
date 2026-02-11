package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandlingDisabledElements {
	@Test
	public void Handling_DisabledElements1() throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an apln
		driver.get("https://demoapps.qspiders.com/ui");
		Thread.sleep(2000);
		
		//identify disabled link and click on it
		driver.findElement(By.xpath("//li[text()='Disabled']")).click();
		
		//identify disabled tf
		WebElement nametf = driver.findElement(By.id("name"));
		
		//handle disabled tf and pass the text using jse
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value=arguments[1]",nametf,"Selenium");
		Thread.sleep(2000);
		
		//close the browser
		driver.quit();
	}
	@Test
	public void Handling_DisabledElements2() throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// maximize the window
		driver.manage().window().maximize();

		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// navigate to an apln
		driver.get("https://demoapps.qspiders.com/ui/button/buttonDisabled?sublist=4");
		Thread.sleep(2000);

		// identify disabled check box and click on it
		WebElement checkbox = driver.findElement(By.id("submit"));

		// enabling the disabled element
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].removeAttribute('disabled')", checkbox);

		Thread.sleep(2000);
		checkbox.click();

		// close the browser.
		driver.quit();
	}
	

}
