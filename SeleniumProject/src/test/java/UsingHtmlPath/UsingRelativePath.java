package UsingHtmlPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingRelativePath {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		//Navigate to an application
		driver.get("file:///C:/Users/kunnu/Desktop/LoginWebPage.html");
		Thread.sleep(3000);
		
		//Identify username textfield and pass the text
		driver.findElement(By.xpath("//input[1]")).sendKeys("selenium");
		Thread.sleep(3000);
		
		//Identify password textfield and enter the text
		driver.findElement(By.xpath("//input[2]")).sendKeys("abc123");
		Thread.sleep(3000);
		
		//Identify login button and click on it
		driver.findElement(By.xpath("//button[1]")).click();
		Thread.sleep(3000);
		
		//Identify forgot password link and click on it
		driver.findElement(By.xpath("//a")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}
}
