package WebelemntMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import PomUtilities.DemoWebShopPomPage;

public class UsingWebElementValidationMethods {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an apln
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);

		
		//create an object for pom utilities
		DemoWebShopPomPage dws = new DemoWebShopPomPage(driver);
		
		//identify searchtf and validate
		WebElement searchtf=dws.getsearchTf();
		if(searchtf.isDisplayed()) {
			searchtf.sendKeys("Mobiles");
			Thread.sleep(3000);

		}else {
			System.out.println("search text field is not displayed");
		}
		
		//identify searchbt and validate if it is enabled
		WebElement searchbtn=dws.getSearchbtn();
		if(searchbtn.isEnabled()) {
			searchbtn.submit();
			Thread.sleep(3000);

		}else {
			System.out.println("Search btn is disabled");
		}
		
		//identify checkbox and select it and validate
		WebElement checkbox=dws.getCheckBox();
		checkbox.click();
		
		Thread.sleep(3000);
		
		if(checkbox.isSelected()) {
			System.out.println("Element is selected");
		}else {
			System.out.println("Element is not selected");
		}
		
		Thread.sleep(3000);

		//close the browser
		driver.quit();
	}
}
