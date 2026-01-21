package com.comcast.crm.ListnerUtility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.genericBaseUtility.BaseClass;

public class ListImpClass implements ITestListener,ISuiteListener  {
	public ExtentReports reports;
	public static ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		// TODO Auto-generated method stub
		//timelapse
		String time=new Date().toString().replace("","_").replace(":","_");
		//Extent reports
		
		//ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report_"+time+".html");
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report_"+time+".html");
		spark.config().setDocumentTitle("Crm test suite result");
		spark.config().setReportName("Crm report");
		spark.config().setTheme(Theme.DARK);
		//add env information and create test
		 reports=new ExtentReports();
		reports.attachReporter(spark);
		reports.setSystemInfo("OS","Windows- 10");
		reports.setSystemInfo("BROWSER","CHROME-100");
		Reporter.log("onStart of Suite",true);

	}
	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		Reporter.log("onFinish of Suite",true);
		reports.flush();
	}


	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		 test=reports.createTest(result.getMethod().getMethodName());
		//System.out.println("============"+result.getMethod().getMethodName()+"============start=========");
		test.log(Status.INFO,"============"+result.getMethod().getMethodName()+"============Started=========");
		Reporter.log("onTestStar of ITestresult",true);
		UtilityClassObject.setTest(test);
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println(result.getMethod().getMethodName()+"========sucess===");
		test.log(Status.PASS,"============"+result.getMethod().getMethodName()+"============Completed=========");
		Reporter.log("onTestStart of ITestresult",true);
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		String testname = result.getMethod().getMethodName();
	     TakesScreenshot ts=(TakesScreenshot)UtilityClassObject.getDriver();
	    String filepath = ts.getScreenshotAs(OutputType.BASE64);
	    String time = new Date().toString().replace("","_").replace(":","_");
	     //test.addScreenCaptureFromPath(filepath,testname+"_"+time) 
	    test.addScreenCaptureFromBase64String(filepath,testname+time);
	    test.log(Status.FAIL,"============"+result.getMethod().getMethodName()+"============FAILURE=========");
	    Reporter.log("onTestFailure of ITestresult",true);
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		Reporter.log("onTest Skipped of ITestresult",true);
		
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		Reporter.log("onTestFailedButWithinSuccessPercentage of ITestresult",true);
		
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		Reporter.log("onTestFailedWithTimeout of ITestresult",true);
			}

	@Override
	public void onStart(ITestContext context) {
		//System.out.println("report congiguration");
		Reporter.log("onStart of ITestContext ",true);
	
		//extentreport
			}

	@Override
	public void onFinish(ITestContext context) {
		
		//System.out.println("report backup");
		Reporter.log("onStart of ITestContext ",true);
		
	}

	
	
	

	
}
