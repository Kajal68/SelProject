package Utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test case started and test case name is : " + result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test case success and test case name is : " + result.getName());

	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test case failed and test case name is : " + result.getName());

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test case skipped and test case name is : " + result.getName());

	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("Test case on start and test case name is : " + result.getName());

	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		System.out.println("Test case on fail and test case name is : " + result.getName());

	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test case started and test case name is : " + context.getName());

	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test case completed and test case name is : " + context.getName());

	}

}
