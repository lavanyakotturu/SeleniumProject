package UsingTestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class UsingDependsOnMethodFlag {
	@Test(dependsOnMethods="register")
	public void login() {
		Reporter.log("login",true);
	}
	
	@Test(groups="smoke")
	public void register() {
		Reporter.log("register",true);
	}
	
	@Test(dependsOnMethods="login")
	public void create() {
		Reporter.log("create", true);
	}
}
