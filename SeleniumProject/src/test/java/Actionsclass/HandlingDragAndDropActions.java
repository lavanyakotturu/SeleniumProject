package Actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class HandlingDragAndDropActions {
	@Test
	public void DrgAndDrop_Actions() throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//implicitwait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an apln
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		//identify dragable element
		WebElement drag_ele1=driver.findElement(By.id("fourth"));
		WebElement drag_ele2 = driver.findElement(By.id("credit2"));
		WebElement drag_ele3 = driver.findElement(By.id("credit1"));
		WebElement drag_ele4 = driver.findElement(By.id("fourth"));
		
		//identify dropable location
		WebElement drop_loc1=driver.findElement(By.id("amt7"));
		WebElement drop_loc2=driver.findElement(By.id("bank"));
		WebElement drop_loc3=driver.findElement(By.id("loan"));
		WebElement drop_loc4=driver.findElement(By.id("amt8"));

		//perform drag and drop actions
		Actions act = new Actions(driver);
		
		act.scrollByAmount(0, 400);
		act.dragAndDrop(drag_ele1, drop_loc1).perform();
		Thread.sleep(3000);
		act.dragAndDrop(drag_ele2, drop_loc2).perform();
		Thread.sleep(3000);
		act.dragAndDrop(drag_ele3, drop_loc3).perform();
		Thread.sleep(3000);
		act.dragAndDrop(drag_ele4, drop_loc4).perform();
		Thread.sleep(3000);
		
		WebElement perfectbtn=driver.findElement(By.linkText("Perfect!"));
		System.out.println(perfectbtn.getText());
		//close the browser
		driver.quit();
	}
}
