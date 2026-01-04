package day46_Listerners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Test;

public class myListener implements ITestListener {

	@Override
	public void onFinish(ITestContext results) {
		System.out.println("After All te tests are executed");

	}

	@Override
	public void onStart(ITestContext results) {
		System.out.println("Before All te tests are executed");

	}

	@Override
	public void onTestFailure(ITestResult results) {
		System.out.println("this is when test is failed");
	}

	@Override
	public void onTestSkipped(ITestResult results) {
		System.out.println("this is when test is skipped");

	}

	@Override
	public void onTestStart(ITestResult results) {
		System.out.println("this is before executing each test methods");

	}

	@Override
	public void onTestSuccess(ITestResult results) {

		System.out.println("this is when test is passed");
	}
}