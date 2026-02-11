package PomUtilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoWebShopPomPage {

	//declaration
	@FindBy(id="small-searchterms")
	private WebElement searchtf;
	
	@FindBy(xpath="//input[@type=\"submit\"]")
	private WebElement searchbtn;
	
	@FindBy(id="As")
	private WebElement checkBox;
	
	@FindBy(xpath="//a[text()='Register']")
	private WebElement registerlink;

	//initialization
	public DemoWebShopPomPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	//utilization
	public WebElement getsearchTf() {
		return searchtf;
	}
	public void getsearchTfClick(String text) {
		searchtf.sendKeys(text);
	}

	public WebElement getSearchbtn() {
		return searchbtn;
	}
	public void getSearchbtnClick() {
		 searchbtn.click();
	}

	public WebElement getCheckBox() {
		return checkBox;
	}

	public void getCheckBoxClick() {
		checkBox.click();
	}	
	public WebElement getRegisterlink() {
		return registerlink;
	}
	
	public void getRegisterlinkClick() {
		registerlink.click();;
	}
}
