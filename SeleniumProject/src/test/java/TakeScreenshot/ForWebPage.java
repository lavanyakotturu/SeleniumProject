package TakeScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class ForWebPage {
	@Test
	public void Test() throws IOException, InterruptedException {
		//Launch the Browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		
		//DownCast
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		//Take screenshot and save in temp. file
		File src = ts.getScreenshotAs(OutputType.FILE);
		Thread.sleep(2000);
		
		//Create an empty file
		File dest = new File("./Screenshot/ss.png");
		
		//Copy screenshot from src to dest
		//FileHandler.copy(src, dest);
		FileUtils.copyFile(src, dest);
		Thread.sleep(2000);
		
		//close the browser
		driver.quit();
	}
}