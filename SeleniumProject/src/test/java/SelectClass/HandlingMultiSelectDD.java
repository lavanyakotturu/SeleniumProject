package SelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import GenericUtilities.WebDriverUtilities;

public class HandlingMultiSelectDD {
		@Test
		public void DD() throws InterruptedException {
			WebDriverUtilities wutil = new WebDriverUtilities();
			
			//Launch the browser
			wutil.launch();
			
			//Maximize the window
			wutil.maximize();
			
			//Implicitly wait
			wutil.waitForElementImplicitly(10);
			
			//Navigate to an application
			wutil.navigateToAnApplication("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
			
			Thread.sleep(2000);
			
			//Identify dropdown
			WebElement dropdown = wutil.driver.findElement(By.id("select-multiple-native"));
			
			Select s = new Select(dropdown);
			Thread.sleep(2000);
			
			// isMultiple()
	        if (s.isMultiple()) {
	            System.out.println("Multi Select DD");
	        } else {
	            System.out.println("Single Select DD");
	        }
	        
	        s.selectByIndex(0);
			Thread.sleep(1000);
			
			s.selectByValue("Mens Casual Premium Slim Fit T-Shirts ");
			Thread.sleep(1000);
			
			s.selectByVisibleText("Mens Cotton Jacket...");
			Thread.sleep(1000);
			
			//Fetch all the options
			List<WebElement> options = s.getOptions();
			for(WebElement ele:options) {
				System.out.println("All options : " +ele.getText());
			}
			
			
			//Fetch the selected option
			List<WebElement> selectedOptions = s.getAllSelectedOptions();
			for(WebElement ele:selectedOptions) {
				System.out.println("Selected options : " +ele.getText());
			}
			
			//Fetch the selected option
			WebElement fsOption = s.getFirstSelectedOption();
			System.out.println("First Selected option : " +fsOption.getText());
			
			s.deselectByIndex(0);
			Thread.sleep(1000);
			
			s.deselectByValue("Mens Casual Premium Slim Fit T-Shirts ");
			Thread.sleep(1000);
			
			s.deselectByVisibleText("Mens Cotton Jacket...");
			Thread.sleep(1000);
			
//			s.deselectAll();
//			Thread.sleep(1000);
			
			//close the browser
			wutil.quit();
		}
}
