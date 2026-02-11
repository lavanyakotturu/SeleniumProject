package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAxes {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an apln
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(2000);
		
		//identify search tf and pass the data
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("vivo"+Keys.ENTER);
		
		//identify 
		WebElement date=driver.findElement(By.xpath("//span[contains(text(),'Vivo T4 Lite 5G P')]/ancestor::div[contains(@class,\"a-section a-spacing-s\")]/descendant::div[contains(text(),'Or fastest delivery ')]/span"));
		System.out.println(date.getText());
		
		Thread.sleep(3000);
		//close the browser
		driver.quit();
	}
}
