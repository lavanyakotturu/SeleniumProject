package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Register{
	public static void main(String[] args) throws InterruptedException {
			//launch the browser
	        WebDriver driver = new ChromeDriver();
	        
	        //maximize the window
	        driver.manage().window().maximize();

	        //navigate to an apln
	        driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
	        Thread.sleep(2000);


	        // identify frst name tf and pass the data
	        driver.findElement(By.xpath("//input[@name='name' and @maxlength='10']")).sendKeys("Kotturu");//using xpath keywors
	        Thread.sleep(1000);


	        // identify last name tf and pass the data
	        driver.findElement(By.xpath("//input[@name='name' and @maxlength='15']")).sendKeys("Lavanya");//using xpath keywors
	        Thread.sleep(1000);


	        // identify email tf and pass the data
	        driver.findElement(By.xpath("//input[contains(@type,'text')][3]")).sendKeys("kotturulavanya41@gmail.com");//using group indexing
	        Thread.sleep(1000);


	        // identify password tf and pass the data
	        driver.findElement(By.xpath("//label[text()='Password']/../following-sibling::div/input[@type='password']")).sendKeys("Lavanya@2003");//using siblings
	        Thread.sleep(1000);


	        // identify repeat password tf and pass the data
	        driver.findElement(By.xpath("//label[text()='Repeat Password']/following-sibling::input[@type='password']")).sendKeys("Lavanya@2003");//using siblings
	        Thread.sleep(1000);


	        // identify Register button and click on it
	      //  driver.findElement(By.xpath("//button[text()='Register']")).click();

	        // identify Clear button and click on it
	      // driver.findElement(By.xpath("//button[text()='Clear']")).click();

	        // identify Reset button and click on it
	      // driver.findElement(By.xpath("//button[text()='Reset']")).click();
	        
	        //identify refresh btn and click on it
	        driver.findElement(By.xpath("//input[@name='refreshbtn']")).click();

	        Thread.sleep(3000);
	        //close the browser
	        driver.quit();
	    }
	}
