package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDynamicElements {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		
		//identify search tf and pass the the text
		driver.findElement(By.name("q")).sendKeys("Chess board"+Keys.ENTER);
		
		Thread.sleep(3000);
	
		//identify price using dependent and independent xpath and print it
		
		//finding price of chessboard using forward and backward traversing (flipkart)
		//WebElement price=driver.findElement(By.xpath("//a[contains(text(),'Chocozone')]/../a[@class=\"fb4uj3\"]/div/div[@class=\"hZ3P6w\"]"));
	
		//finding price of chessboard using ancestor and descendant axes (flipkart)
	//	WebElement price=driver.findElement(By.xpath("//a[contains(text(),'Chocozone F')]/ancestor::div[@class='RGLWAk']/descendant::div[@class='hZ3P6w']"));
		
		//finding price of chessboard using parent and child axes (flipkart)
	//	WebElement price=driver.findElement(By.xpath("//a[contains(text(),'Chocozone F')]/parent::div/child::a[@class=\"fb4uj3\"]/child::div/child::div[@class='hZ3P6w']"));
		
		
		//finding price of chessboard using siblings (flipkart)
		WebElement price=driver.findElement(By.xpath("//a[contains(text(),'Chocozone F')]/../a/following-sibling::a/following-sibling::a/child::div/child::div[@class=\"hZ3P6w\"]"));
	
		System.out.println(price.getText());
		
		//close the browser
		driver.quit();
	}
}
