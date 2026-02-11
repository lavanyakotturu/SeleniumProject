package GenericUtilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtilities {
	public WebDriver driver=null;
	public void launch() {
	 driver=new ChromeDriver();
	}
	public void maximize() {
		driver.manage().window().maximize();
	}
	public void navigateToAnApplication(String url) {
		driver.get(url);
	}
	public String fetchTitle() {
		String title=driver.getTitle();
		return title;
	}
	public String fetchCurrentUrl() {
		String url=driver.getCurrentUrl();
		return url;
	}
	public String getPageSource() {
		String source=driver.getPageSource();
		return source;
	}
	public void minimize() {
		driver.manage().window().minimize();
	}
	public void fullScreen() {
		driver.manage().window().fullscreen();
	}
	public Dimension getSize() {
		Dimension size=driver.manage().window().getSize();
		return size;
	}
	public Point getPosition() {
		Point position=driver.manage().window().getPosition();
		return position;
	}
	public void setSize(int w,int h) {
		Dimension dim=new Dimension(w,h);
		driver.manage().window().setSize(dim);
	}
	public void setPosition(int x,int y) {
		Point position1=new Point(x,y);
		driver.manage().window().setPosition(position1);
	}
	public void back() {
		driver.navigate().back();
	}
	public void forward() {
		driver.navigate().forward();
	}
	public void refresh() {
		driver.navigate().refresh();
	}
	public void navigateUSingStringURL(String url) {
		driver.navigate().to(url);
	}
	public void navigateToWebpageUsingURL(String url) throws MalformedURLException {
		driver.navigate().to(new URL(url));
	}
	public String getWindowId() {
		String windowId=driver.getWindowHandle();
		return windowId;
	}
	public Set<String> getWindowIds() {
		Set<String> windowIds=driver.getWindowHandles();
		return windowIds;
	}
	public void switchToWindow(String id) {
		driver.switchTo().window(id);
	}
	public void close() {
		driver.close();
	}
	public void quit() {
		driver.quit();
	}
	//implicit wait
	public void waitForElementImplicitly(long time) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
	}
	// EXPLICIT Wait
	
	// Condition 1 : Wait for element to be visible
	public WebElement waitForElementVisibility(long time, WebElement element) {
	     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
	     return wait.until(ExpectedConditions.visibilityOf(element));
	}

	// Condition 2 :  Wait for element to be clickable
	public WebElement waitForElementToBeClickable(long time, WebElement element) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
	    return wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	// Condition 3 : Wait for title to contain text
	 public boolean waitForTitleContains(long time, String titleText) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
	    return wait.until(ExpectedConditions.titleContains(titleText));
	 }
}
