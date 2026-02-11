package Actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MouseOverAndKeyboardActions {
	@Test
	public void mouseOverAndKeyboard_Action() {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// maximize the browser
		driver.manage().window().maximize();

		// implicitwait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// navigate to an apln
		driver.get("https://www.flipkart.com/");

		Actions act = new Actions(driver);
		WebElement searchtf=driver.findElement(By.name("q"));
		act.moveToElement(searchtf).click().keyDown(Keys.SHIFT).sendKeys("Mobile").keyUp(Keys.SHIFT).build().perform();
		
		act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		//act.sendKeys(Keys.ENTER).perform();
		
		//close the browser
		driver.quit();
	}
}
