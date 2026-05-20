package com.hm.testutility;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class ListenersUtility implements ITestListener {
	
	ExtentReports report;
	String methodName;
	ExtentTest test;
	
	@Override
	public void onStart(ITestContext arg0) {
		report = ReportsUtility.generateReport("extentReport");
		
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		test = report.createTest(methodName);
		test.log(Status.INFO, "Test method "+methodName+" started executing");
		
	}

	@Override
	public void onTestSuccess(ITestResult arg0) {
		test.log(Status.PASS, "Test method "+methodName+" executed successfully");
	}
	
	@Override
	public void onTestSkipped(ITestResult arg0) {
		test.log(Status.SKIP, "Test method "+methodName+" skipped");
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		String screenshot = DriverUtility.getInstance().captureScreenshot(methodName);
		test.log(Status.FAIL, "Test method "+methodName+" failed -"+result.getThrowable());
		test.addScreenCaptureFromPath(screenshot);
		
	}
	
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onFinish(ITestContext arg0) {
		report.flush();
		
	}
	

}
