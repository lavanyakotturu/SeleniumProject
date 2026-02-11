package popups;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import GenericUtilities.WebDriverUtilities;

public class HandlingfileUploadPopup {
	@Test
	public void usingSendKeys() throws InterruptedException {
		WebDriverUtilities wutil = new WebDriverUtilities();

		// launch the browser
		wutil.launch();

		// maximize the window
		wutil.maximize();

		// implicit wait
		wutil.waitForElementImplicitly(20);

		// navigate to an apln
		wutil.navigateToAnApplication("https://the-internet.herokuapp.com/upload");
		Thread.sleep(2000);
		
		//identifychoose file btn and upload file
		wutil.driver.findElement(By.id("file-upload")).sendKeys("C:\\Users\\Lavanya\\OneDrive\\Desktop\\Linux QuickStart.pdf");
		Thread.sleep(2000);
		
		//identify upload btn and click on it
		wutil.driver.findElement(By.id("file-submit")).submit();
		Thread.sleep(2000);
		
		//close the browser
		wutil.quit();		
	}
	@Test
	public void UsingRobotClass() throws InterruptedException, AWTException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an apln
		driver.get("https://the-internet.herokuapp.com/upload");
		
		//identify choosefile btn and click on it
		WebElement choosefilebtn = driver.findElement(By.id("file-upload"));
		
		Actions act=new Actions(driver);
		act.click(choosefilebtn).perform();
		Thread.sleep(2000);
		
		//copy the file path
		StringSelection str=new StringSelection("C:\\Users\\Lavanya\\OneDrive\\Desktop\\Linux QuickStart.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		Thread.sleep(2000);
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		// identify upload btn and click on it
		driver.findElement(By.id("file-submit")).submit();
		Thread.sleep(2000);

		// close the browser
		driver.quit();
		
	}
}
