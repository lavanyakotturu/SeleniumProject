package popups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandlingAlertPopups {
	@Test
	public void Handling_Alerts() throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// maximize the window
		driver.manage().window().maximize();

		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// navigate to an apln
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(2000);
		
		//identify alert button and click on it
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		Thread.sleep(2000);

		//switch the control to alert popup
		Alert al = driver.switchTo().alert();
		System.out.println(al.getText());
		al.accept();
		//al.dismiss();
		
		Thread.sleep(2000);
		
		//identify result and print the text
		String res = driver.findElement(By.id("result")).getText();
		System.out.println("Result :"+res);
		
		//close the browser
		driver.quit();
	}
	
	@Test
	public void Handling_confirmation() throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// maximize the window
		driver.manage().window().maximize();

		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// navigate to an apln
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(2000);	
		
		//identify confirm btn and click on it
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		Thread.sleep(2000);	

		//switch the driver control to confirmation popup
		Alert al = driver.switchTo().alert();
		System.out.println(al.getText());
		al.accept();
		
		//identify result and print the text
		String res = driver.findElement(By.id("result")).getText();
		System.out.println(res);
		
		//close the browser
		driver.quit();	
	}
	@Test
	public void Handling_Prompt() throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// maximize the window
		driver.manage().window().maximize();

		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// navigate to an apln
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(2000);	
		
		//identify confirm btn and click on it
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Thread.sleep(2000);	

		//switch the driver control to confirmation popup
		Alert al = driver.switchTo().alert();
		System.out.println(al.getText());
		al.sendKeys("Selenium");
		al.accept();
		
		//identify result and print the text
		String res = driver.findElement(By.id("result")).getText();
		System.out.println(res);
		
		//close the browser
		driver.quit();	
	}	
}
