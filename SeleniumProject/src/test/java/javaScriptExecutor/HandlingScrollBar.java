package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandlingScrollBar {
	@Test
	public void Handling_ScrollBar() throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an apln
		driver.get("https://www.shaadi.com/");
		
		Thread.sleep(2000);
		
		//scroll the webpage using hardcoded co-ordinates
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,1000)");
		Thread.sleep(2000);
		
		//scroll the webpage using element reference
		WebElement needhelp=driver.findElement(By.xpath("//div[text()='Need Help?']"));
		
	//	js.executeScript("arguments[0].scrollIntoView(true)", needhelp);
		
		//scroll the webpage using element coordinates
		int xaxis=needhelp.getLocation().getX();
		int yaxis=needhelp.getLocation().getY();
		
	//	js.executeScript("window.scrollBy("+xaxis+","+yaxis+")");
//		js.executeScript("window.scrollBy(arguments[0],arguments[1])",xaxis,yaxis);
		
		//scroll till bottom of the webpage
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(2000);

		//scroll till top of the webpage
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		Thread.sleep(2000);

		//close the browser
		driver.quit();
		
	}
}
