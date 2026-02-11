package PomUtilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FBLoginPomPage {
	
	//Declaration
	@FindBy(xpath="//h2")
	private WebElement header;
	
	@FindBy(id="email")
	private WebElement untf;
	
	@FindBy(name="pass")
	private WebElement pswdtf;
	
	@FindBy(xpath="//button[text()='Log in']")
	private WebElement loginbtn;
	
	@FindBy(linkText="Forgotten password?")
	private WebElement frgtpswdlink;

	//Initialization
	public FBLoginPomPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	//utilization
	public WebElement getHeader() {
		return header;
	}

	public WebElement getUntf() {
		return untf;
	}

	public WebElement getPswdtf() {
		return pswdtf;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}

	public WebElement getFrgtpswdlink() {
		return frgtpswdlink;
	}	
}
