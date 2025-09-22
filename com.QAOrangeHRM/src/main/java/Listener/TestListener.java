package Listener;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;

import Driver.DriverFactory;
import Reports.ExtentManager;
import Utility.SeleniumUtils;

public class TestListener implements ITestListener 
{
	private WebDriver driver;
	@Override
	public void onStart(ITestContext context) {

        ExtentManager.initReport();
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentManager.createTest(result.getMethod().getMethodName());
		ExtentManager.getTest().log(Status.INFO, "Starting test: " + result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		ExtentManager.getTest().log(Status.PASS, "Test Passed: " + result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		driver =DriverFactory.getDriver();
		String path = SeleniumUtils.takeScreenshot(driver, result.getMethod().getMethodName());
		ExtentManager.getTest().log(Status.FAIL, "Test Failed: " + result.getThrowable());
		ExtentManager.getTest().addScreenCaptureFromPath(path);
	}

	@Override
	public void onTestSkipped(ITestResult result) {

		ExtentManager.getTest().log(Status.SKIP, "Test Skipped: " + result.getName());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {

		ExtentManager.getTest().log(Status.FAIL, "Test Failed on what timeout: " + result.getThrowable());
	}

	@Override
	public void onFinish(ITestContext context) {

		  ExtentManager.flushReport();
	}

}
