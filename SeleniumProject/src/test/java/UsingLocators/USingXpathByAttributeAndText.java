package UsingLocators;

import org.openqa.selenium.By;

import GenericUtilities.WebDriverUtilities;

public class USingXpathByAttributeAndText {
	public static void main(String[] args) throws InterruptedException {
		WebDriverUtilities wutil=new WebDriverUtilities();
		
		//launch the browser
		wutil.launch();
		
		//maximize
		wutil.maximize();
		
		//navigate
		wutil.navigateToAnApplication("https://the-internet.herokuapp.com/login");
		
		//identify the usnm tf using Xpath by attribute and pass the text
		wutil.driver.findElement(By.xpath("//input[@type='text']")).sendKeys("tomsmith");
		
		//identify the usnm tf using Xpath by attribute and pass the text
		wutil.driver.findElement(By.xpath("//input[@type='password']")).sendKeys("SuperSecretPassword!");
		
		//identify login button using xpath by text
		wutil.driver.findElement(By.xpath("//i[text()=' Login']")).click();

		Thread.sleep(3000);
		wutil.quit();
	}
}
