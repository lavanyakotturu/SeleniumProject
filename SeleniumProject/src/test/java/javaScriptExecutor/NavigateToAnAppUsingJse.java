package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NavigateToAnAppUsingJse {
	@Test
	public void Handling_DisabledElements3() throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// maximize the window
		driver.manage().window().maximize();

		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an appln using JSE
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.location=arguments[0]", "https://demoapps.qspiders.com/ui?scenario=1");
		
		Thread.sleep(2000);
		
		//fettch the title
		System.out.println("Title :"+js.executeScript("return document.title"));
		
		//fetch the url
		System.out.println("Url :"+js.executeScript("return document.URL"));
		
		//refresh the webpage
		js.executeScript("history.go(0)");

		Thread.sleep(3000);
		driver.quit();
	}
}
