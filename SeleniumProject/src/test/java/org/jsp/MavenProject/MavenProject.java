package org.jsp.MavenProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MavenProject {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		Thread.sleep(3000);
		
		//minimize the window
		driver.manage().window().minimize();
		Thread.sleep(3000);

		//navigate to amazon
		driver.get("https://www.amazon.in/");
	}
}
