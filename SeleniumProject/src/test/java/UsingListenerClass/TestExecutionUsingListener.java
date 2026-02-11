package UsingListenerClass;


import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import BaseClassUtilities.BaseClass;

@Listeners(ListenerUtilities.Listeners.class)
public class TestExecutionUsingListener extends BaseClass {
@Test
public void create () {
	Reporter.log("Test Execution create",true);
}
@Test
public void modify() {
	Reporter.log("Test Execution modify",true);
}

}
