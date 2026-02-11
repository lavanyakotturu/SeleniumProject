package ListenerUtilities;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Listeners implements ITestListener,ISuiteListener{

	@Override
	public void onStart(ISuite suite) {
		Reporter.log("config Adv Reports -on start",true);
	}

	@Override
	public void onFinish(ISuite suite) {
		Reporter.log("Reports back up -on finish",true);
	}

	@Override
	public void onTestStart(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		Reporter.log(testname+"TestScrit execution started",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("Test Execution Success",true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("Test Execution Failure",true);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("Test Execution Skiepped",true);
	}
	

}
