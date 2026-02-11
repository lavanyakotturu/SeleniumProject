package SelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import GenericUtilities.WebDriverUtilities;

public class UsingSingleSelectDD {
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
		wutil.navigateToAnApplication("https://www.amazon.com/");
		
		Thread.sleep(2000);
		
		//Identify dropdown
		WebElement dropdown = wutil.driver.findElement(By.id("searchDropdownBox"));
		
		Select s = new Select(dropdown);
		s.selectByIndex(7);
		Thread.sleep(2000);
		
		s.selectByValue("search-alias=stripbooks-intl-ship");
		Thread.sleep(2000);
		
		s.selectByVisibleText("Movies & TV");
		Thread.sleep(2000);
		
		//Fetch all the options
		List<WebElement> options = s.getOptions();
		for(WebElement ele:options) {
			System.out.println("All options : " +ele.getText());
		}
		
		//Identify dropdown type
		if(s.isMultiple()) {
			System.out.println("Multiple Select DD");
		} else {
			System.out.println("Single Select DD");
		}
		
		//Fetch the selected option
		List<WebElement> selectedOptions = s.getAllSelectedOptions();
		for(WebElement ele:selectedOptions) {
			System.out.println("Selected options : " +ele.getText());
		}
		
		//Fetch the selected option
		WebElement fsOption = s.getFirstSelectedOption();
		System.out.println("First Selected option : " +fsOption.getText());
		
		//close the browser
		wutil.quit();
	}
}
