package UsingLocators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWebElements {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.facebook.com/");
		
		Thread.sleep(2000);
		
		//identify all the links using tagname and findelements
		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		for(WebElement ele:links) {
			System.out.println(ele.getText());
			if(ele.getText().contains("Privacy Policy")) {
				ele.click();
				break;
			}else {
				System.out.println("Link Not Found");
			}
		}
		driver.quit();
	}
}
