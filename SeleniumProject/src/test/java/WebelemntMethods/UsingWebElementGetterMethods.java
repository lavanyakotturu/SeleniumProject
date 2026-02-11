package WebelemntMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import PomUtilities.FBLoginPomPage;

public class UsingWebElementGetterMethods {
	public static void main(String[] args) {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an apln
		driver.get("https://www.facebook.com/");
		
		//create an object for fb login pom page
		FBLoginPomPage fb = new FBLoginPomPage(driver);
		
		//call untf() and pass the data
		WebElement untf=fb.getUntf();
		untf.sendKeys("selenium");
		System.out.println("TagName :"+untf.getTagName());
		System.out.println("attribute value :"+untf.getAttribute("id"));
		System.out.println("Size :"+untf.getSize());
		System.out.println("Location :"+untf.getLocation());
		System.out.println("width :"+untf.getRect().getWidth());
		System.out.println("Height :"+untf.getRect().getHeight());
		System.out.println("X :"+untf.getRect().getX());
		System.out.println("Y :"+untf.getRect().getY());
		System.out.println("font :"+untf.getCssValue("font"));

		
		System.out.println("==================================================");
		
		//call pwdtf() and pass the text
		WebElement pwdtf=fb.getPswdtf();
		pwdtf.sendKeys("abc123");
		System.out.println("TagName :"+pwdtf.getTagName());
		System.out.println("attribute value :"+pwdtf.getAttribute("id"));
		System.out.println("Size :"+pwdtf.getSize());
		System.out.println("Location :"+pwdtf.getLocation());
		System.out.println("width :"+pwdtf.getRect().getWidth());
		System.out.println("Height :"+pwdtf.getRect().getHeight());
		System.out.println("X :"+pwdtf.getRect().getX());
		System.out.println("Y :"+pwdtf.getRect().getY());
		System.out.println("font :"+pwdtf.getCssValue("font"));


		System.out.println("==================================================");

		//call loginbtn() and click on it
		WebElement lgnbtn=fb.getLoginbtn();
		System.out.println("Text :"+lgnbtn.getText());
		System.out.println("TagName :"+lgnbtn.getTagName());
		System.out.println("attribute value :"+lgnbtn.getAttribute("type"));
		System.out.println("Size :"+lgnbtn.getSize());
		System.out.println("Location :"+lgnbtn.getLocation());
		System.out.println("width :"+pwdtf.getRect().getWidth());
		System.out.println("Height :"+pwdtf.getRect().getHeight());
		System.out.println("X :"+lgnbtn.getRect().getX());
		System.out.println("Y :"+pwdtf.getRect().getY());
		System.out.println("color :"+lgnbtn.getCssValue("color"));
		
		//lgnbtn.submit();

		System.out.println("===================================================");
		
		//call frgtpwdlink() and click on it
		WebElement frgtpwdlink=fb.getFrgtpswdlink();
		System.out.println("Text :"+frgtpwdlink.getText());
		System.out.println("attribute value :"+frgtpwdlink.getAttribute("text"));
		System.out.println("TagName :"+frgtpwdlink.getTagName());
		System.out.println("Size :"+frgtpwdlink.getSize());
		System.out.println("Location :"+frgtpwdlink.getLocation());
		System.out.println("width :"+frgtpwdlink.getRect().getWidth());
		System.out.println("Height :"+frgtpwdlink.getRect().getHeight());
		System.out.println("X :"+frgtpwdlink.getRect().getX());
		System.out.println("Y :"+frgtpwdlink.getRect().getY());
		System.out.println("color :"+frgtpwdlink.getCssValue("color"));
		frgtpwdlink.click();

		//close the browser
		driver.quit();
	}
}
