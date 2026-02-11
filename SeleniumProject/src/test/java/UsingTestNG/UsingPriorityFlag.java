package UsingTestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class UsingPriorityFlag {
	@Test(priority=2,groups="ft")
	public void login() {
		Reporter.log("login",true);
	}
	
	@Test(priority=1,groups="smoke")
	public void register() {
		Reporter.log("register",true);
	}
	
	@Test(priority=3)
	public void create() {
		Reporter.log("create", true);
	}
}
