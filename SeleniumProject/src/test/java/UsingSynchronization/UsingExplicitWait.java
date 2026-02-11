package UsingSynchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import GenericUtilities.WebDriverUtilities;

public class UsingExplicitWait {

	@Test
	public void visibility() {
		WebDriverUtilities wutil=new WebDriverUtilities();
		
		//launch the browser
		wutil.launch();
		
		//maximize 
		wutil.maximize();
		
		//implicit wait
		wutil.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate 
		wutil.navigateToAnApplication("https://www.shoppersstack.com/");
		
		//wait until title is visible on the webpage
		WebDriverWait wait=new WebDriverWait(wutil.driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleContains("ShoppersStack"));
		
		System.out.println("Titile is visible on webpage");
		
		//wait until element is visble on webpage
		WebElement login = wutil.driver.findElement(By.id("loginBtn"));
		wait.until(ExpectedConditions.visibilityOf(login));
		
		System.out.println("Login button is visble on the webpage");
		
		//wait until element is clickable on the webpage
		wait.until(ExpectedConditions.elementToBeClickable(login));
		login.click();

		//close the browser
		wutil.quit();
				
	}
	
}
