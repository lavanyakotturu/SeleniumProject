package UsingRelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingToLeftOfAndToRightOfMethods {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
				
		//navigate to an apln
		driver.get("https://www.flipkart.com/");
		
		//identify cart link 
		WebElement cart=driver.findElement(By.xpath("//img[contains(@alt,'Cart')]"));
		
		//identify login
		WebElement login=driver.findElement(RelativeLocator.with(By.tagName("a")).toLeftOf(cart));
		login.click();
		Thread.sleep(3000);
		
		//navigate to previous webpage
		driver.navigate().back();
		Thread.sleep(3000);
		
		//identify crosss icon and click on it
		driver.findElement(By.xpath("//span[text()='✕']")).click();
		Thread.sleep(3000);
		
		//identify cart element 
		WebElement cart2=driver.findElement(By.xpath("//img[contains(@alt,'Cart')]"));

		//identify become a seller
		WebElement becomeASeller=driver.findElement(RelativeLocator.with(By.tagName("a")).toRightOf(cart2));
		becomeASeller.click();
		
		Thread.sleep(3000);
		
		driver.quit();
	}
}
