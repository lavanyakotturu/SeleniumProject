package PomUtilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoAppsPomPage {
	
	//declare
	@FindBy(id="name")
	private WebElement nametf;
	
	@FindBy(id="email")
	private WebElement emailidtf;
	
	@FindBy(id="password")
	private WebElement pswdtf;
	
	@FindBy(xpath="//button[text()='Register']")
	private WebElement registerbtn;
	
	//initialize
	public DemoAppsPomPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	//utilization
	public WebElement getNametf() {
		return nametf;
	}

	public WebElement getEmailidtf() {
		return emailidtf;
	}

	public WebElement getPswdtf() {
		return pswdtf;
	}

	public WebElement getRegisterbtn() {
		return registerbtn;
	}	
}
