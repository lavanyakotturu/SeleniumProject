package UsingHtmlPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsolutePath {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("file:///C:/Users/Lavanya/OneDrive/Desktop/.html/LoginWebPAge.html");
		Thread.sleep(3000);
		
		//identify username tf
		WebElement untf=driver.findElement(By.xpath("html/body/input[1]"));
		untf.sendKeys("Selenium");
		Thread.sleep(3000);
		
		//identify pwd tf
		WebElement pwdtf=driver.findElement(By.xpath("html/body/input[2]"));
		pwdtf.sendKeys("Lavs@123");
		Thread.sleep(3000);
		
		//identify login button and click on it
		driver.findElement(By.xpath("html/body/button[1]")).click();
		Thread.sleep(3000);
		
		//identify forgot password and click on it
		driver.findElement(By.xpath("html/body/a")).click();
		Thread.sleep(3000);
		
		driver.quit();
		
	}
}
