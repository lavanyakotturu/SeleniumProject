package UsingListenerClass;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseClassUtilities.BaseClass;
@Listeners(ListenerUtilities.Listeners.class)
public class UsingIRetryAnalyser extends BaseClass{
	@Test(retryAnalyzer=ListenerUtilities.RetryAnalyser.class)
	public void scenarioTest() {
		System.out.println("Test");
		Assert.fail();
	}

}
