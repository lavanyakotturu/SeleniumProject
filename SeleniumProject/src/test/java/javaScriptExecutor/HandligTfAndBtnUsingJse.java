package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandligTfAndBtnUsingJse {
	@Test
	public void Handling_DisabledElements3() throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// maximize the window
		driver.manage().window().maximize();

		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// navigate to an apln
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		
		//identify nametf and pass the text
		WebElement nameTf = driver.findElement(By.id("name"));
		WebElement regBtn = driver.findElement(By.xpath("//button[text()='Register']"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].value=arguments[1]", nameTf,"Selenium");
		
		Thread.sleep(2000);

		js.executeScript("arguments[0].click()", regBtn);
		
		Thread.sleep(2000);
		//close the browser
		driver.quit();
		
	}
}
