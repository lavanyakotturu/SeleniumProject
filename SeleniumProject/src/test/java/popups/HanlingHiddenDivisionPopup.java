package popups;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class HanlingHiddenDivisionPopup {
	@Test
	public void Handling_HiddenDivision() throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// maximize the window
		driver.manage().window().maximize();

		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// navigate to an apln
		driver.get("https://demoapps.qspiders.com/ui/hidden?sublist=0");
		Thread.sleep(2000);
		
		//identify add customer btn and click on it
		driver.findElement(By.xpath("//button[text()='Add Customer']")).click();
		String name = "selenium";
		driver.findElement(By.id("customerName")).sendKeys(name);
		
		driver.findElement(By.id("customerEmail")).sendKeys("abc@gmail.com");
		
		WebElement dropdown = driver.findElement(By.id("prod"));
		
		Select s = new Select(dropdown);
		
		s.selectByVisibleText("Mobile");
		Thread.sleep(2000);
		
		WebElement msg = driver.findElement(By.id("message"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value=arguments[1]", msg,"hello");
        Thread.sleep(2000);
        
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		Thread.sleep(2000);
		
//		WebElement ele = driver.findElement(By.xpath("//tbody/tr[5]/td[1]"));
//		Thread.sleep(2000);
//		
//		if(ele.getText().contains("sel")) {
//			System.out.println("customer added successfully");
//		}else {
//			System.out.println("customer is not added to the list");
//		}
		
		//identify the name from the table to validate
		String nameText = driver.findElement(By.xpath("//td[text()='"+name+"']")).getText();
		
		if(nameText.contains(name)) {
			System.out.println(name+"test pass");
		}else {
			System.out.println(name+"test fail");
		}
		

		driver.quit();
	}
}
