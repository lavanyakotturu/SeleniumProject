package Actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class HandlingRightClickAndLeftClick {
	@Test
	public void Demo() throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// maximize the window
		driver.manage().window().maximize();

		// implict wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// navigate to an apln
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");

		Thread.sleep(3000);

		// identify right click me to see alert and right click on it
		Actions act = new Actions(driver);
		WebElement btn1=driver.findElement(By.xpath("//span[contains(text(),'right c')]"));
		act.contextClick(btn1).perform();

		Thread.sleep(3000);
		
		driver.navigate().refresh();
		Thread.sleep(3000);
		
		// identify double click me to see alert and right click on it
		WebElement btn2=driver.findElement(By.xpath("//button[contains(text(),'Double')]"));
		act.doubleClick(btn2).perform();
		
		Thread.sleep(3000);
		//close the browser
		driver.quit();
		
	}
}
