package popups;

import org.testng.annotations.Test;

import GenericUtilities.WebDriverUtilities;

public class HandlingAuthenticationPopup {
	@Test
	public void AuthenticationPopup() throws InterruptedException {
		WebDriverUtilities wutil=new WebDriverUtilities();
		
		//launch the browser
		wutil.launch();
		
		//maximize the window
		wutil.maximize();
		
		//implicit wait
		wutil.waitForElementImplicitly(20);
		
		//navigate to an apln
		wutil.navigateToAnApplication("https://admin:admin@demoapps.qspiders.com/ui/auth?sublist=0");
		Thread.sleep(2000);
		//close the browser
		wutil.quit();
	}
}
