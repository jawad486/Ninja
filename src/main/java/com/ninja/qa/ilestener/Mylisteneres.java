package com.ninja.qa.ilestener;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.ninja.qa.utils.ExtentReporter;
import com.ninja.qa.utils.Utilities;

public class Mylisteneres implements ITestListener {

	ExtentReports extentReports;
	ExtentTest extentTest;

	@Override
	public void onStart(ITestContext context) {
		extentReports = ExtentReporter.generateExtentReport();

	}

	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getName();
		extentTest = extentReports.createTest(testName);
		extentTest.log(Status.INFO, testName + "Started executing");

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getName();
		extentTest.log(Status.PASS, testName + "got successfully executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {

		String testName = result.getName();
		
	WebDriver driver =null ;
	try {
		driver = (WebDriver)result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
	} catch (IllegalArgumentException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IllegalAccessException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (NoSuchFieldException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SecurityException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	String destinationScreenShotPath =Utilities.captureScreenShot(driver, result.getName());
	extentTest.addScreenCaptureFromPath(destinationScreenShotPath);
		extentTest.log(Status.INFO,result.getThrowable());
		extentTest.log(Status.FAIL, testName + "got failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {

		String testName = result.getName();
		
		extentTest.log(Status.INFO,result.getThrowable());
		extentTest.log(Status.SKIP, testName+"got skipped");
	}

	@Override
	public void onFinish(ITestContext context) {
		extentReports.flush();
		String pathOfExtentReport=System.getProperty("user.dir")+"\\test-output\\ExtentReports\\extentReport.html";
		File extentRe=new File(pathOfExtentReport)
;		try {
	Desktop.getDesktop().browse(extentRe.toURI());
} catch (IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
		
	}

}
