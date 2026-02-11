package UsingRelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

import PomUtilities.FBLoginPomPage;

public class UsingNearMethod {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an apln
		driver.get("https://www.facebook.com/");
		
//		//identify password tf and pass the data
//		WebElement pwd=driver.findElement(By.id("pass"));
//		pwd.sendKeys("abc123");
//		
//		//identify login tf using near method
//		WebElement logintf=driver.findElement(RelativeLocator.with(By.tagName("input")).near(pwd));
//		logintf.sendKeys("Selenium");
//		
//		WebElement loginbtn=driver.findElement(RelativeLocator.with(By.tagName("button")).near(pwd));
//	 //loginbtn.click();
//		
//		WebElement cancelbtn=driver.findElement(RelativeLocator.with(By.tagName("a")).near(loginbtn)).click();	
	
		
		FBLoginPomPage fb = new FBLoginPomPage(driver);
		
		WebElement untf=fb.getUntf();
		untf.sendKeys("Selenium");
		
		WebElement pswdtf=driver.findElement(RelativeLocator.with(By.tagName("input")).near(untf));
		pswdtf.sendKeys("abc123");
		
		WebElement loginbtn=driver.findElement(RelativeLocator.with(By.tagName("button")).near(pswdtf));
	//	loginbtn.click();
		
		WebElement frgtpwdlink=driver.findElement(RelativeLocator.with(By.tagName("a")).near(loginbtn));
		frgtpwdlink.click();
		
		Thread.sleep(3000);
		driver.quit();
	}
}
