package BaseClassUtilities;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {

	@BeforeSuite
	public void bs() {
		Reporter.log("connect to the DataBase -bs",true);
	}
	
	@BeforeClass
	public void bc() {
		Reporter.log("lunch the browser -bc",true);
	}
	@BeforeMethod
	public void bm() {
		Reporter.log("Login-bm",true);
	}
		@BeforeTest
		public void bt() {
			Reporter.log("cong parallerl execution-bt",true);
	}
		@AfterClass
		public void ac() {
			Reporter.log("Quite the browser-ac",true);
		}
		@AfterMethod
		public void am() {
			Reporter.log("logout-am",true);
		}
		@AfterSuite
		public void as() {
			Reporter.log("disconnect to the Database-as",true);
		}
		@AfterTest
		public void at() {
			Reporter.log("close the parallerl execution -at",true);
		}
		
}
