package assertions;

import static org.testng.Assert.assertNull;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UsingHardAssert {
	@Test
	public void hardAssert() {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an apln
		driver.get("https://www.flipkart.com/");
		
		//validate the webpage
		String acturl=driver.getCurrentUrl();
		String expurl="https://www.flipkart.com/";
		
//		if(acturl.contains(expurl)) {
//			System.out.println("test pass");
//		}else {
//			System.out.println("test fail");
//		}
		
		Assert.assertEquals(acturl, expurl,"validating url");
		
		Assert.assertTrue(acturl.contains(expurl),"validating url using assert true");
		
	//	Assert.assertNull(expurl,"validating expurl");
		
		Assert.fail();
		
		//close the browser
		driver.quit();
	}
	
}
