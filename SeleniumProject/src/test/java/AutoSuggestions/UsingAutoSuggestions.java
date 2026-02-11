package AutoSuggestions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class UsingAutoSuggestions {
	@Test
	public void autosugg() throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an apln
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		
		//identify search tf and pass the text
		driver.findElement(By.id("APjFqb")).sendKeys("selen");
		
		//identify all auto sugg
		List<WebElement> sugg=driver.findElements(By.xpath("//span[text()='selen']"));
		
		for (WebElement ele : sugg) {
			System.out.println(ele.getText());
			if(ele.getText().contains("testing")) {
				ele.click();
				Thread.sleep(3000);
				break;
			}
		}

		//close the browser
		driver.quit();	
	}
}
