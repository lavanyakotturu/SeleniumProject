package UsingTestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {
	@Test
	public void demo() {
		//System.out.println("test");
		Reporter.log("test",true);
	}
}
