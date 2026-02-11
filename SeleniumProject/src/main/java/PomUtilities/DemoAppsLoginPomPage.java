package PomUtilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoAppsLoginPomPage {
	
	//declare
	@FindBy(id="email")
	private WebElement emailid;
	
	@FindBy(id="password")
	private WebElement pswdtf;
	
	@FindBy(xpath="//button[text()='Login']")
	private WebElement loginbtn;
	
	//Initialize
	public DemoAppsLoginPomPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	//utilize
	public WebElement getEmailid() {
		return emailid;
	}

	public WebElement getPswdtf() {
		return pswdtf;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}
	
	
	
}
