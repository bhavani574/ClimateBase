package cb.listenerUtility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import cb.baseUtility.BaseClass;
import cb.webDriverUtility.UtilityClassObject;


public class ListernerImpClass implements ITestListener,ISuiteListener {

	public ExtentReports report;
	public static ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		
		System.out.println("Report configuration");
		//spark report config
		String time=new Date().toString().replace(" ","_").replace(":","_");
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report"+time+".html");
		spark.config().setDocumentTitle("CRM testsuite results");
		spark.config().setReportName("crm report");
		spark.config().setTheme(Theme.STANDARD);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os","windows-10");
		report.setSystemInfo("BROWSER","CHROME-100");
		
		
			}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("Report backup");
		report.flush();
		
	}

	@Override
	public void onTestStart(ITestResult result) {
		
		System.out.println("==>"+result.getMethod().getMethodName()+"===>END===>");
		test = report.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);
		test.log(Status.INFO,result.getMethod().getMethodName()+"====>Started==>");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testName=result.getMethod().getMethodName();
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;//1st step
		  File temp=ts.getScreenshotAs(OutputType.FILE);//2nd step
		  String time=new Date().toString().replace(" ","_").replace(":","_");
		  String filepath = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(filepath,testName+"_"+ time);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName=result.getMethod().getMethodName();
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;//1st step
		  File temp=ts.getScreenshotAs(OutputType.FILE);//2nd step
		  String time=new Date().toString().replace(" ","_").replace(":","_");
		  String filepath = ts.getScreenshotAs(OutputType.BASE64);
		  test.addScreenCaptureFromBase64String(filepath,testName+"_"+ time);
		  test.log(Status.FAIL,result.getMethod().getMethodName()+"==>Failed<==");
	}
		
	@Override
	public void onTestSkipped(ITestResult result) {
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		
	}

	@Override
	public void onFinish(ITestContext context) {
	}
	
}















	
	
//	public ExtentReports report;
//	public static ExtentTest test;
//	
//	public void onStart(ISuite suite)
//	{	
//		System.out.println("Report configuration");
//		//spark report config
//		String time=new Date().toString().replace(" ","_").replace(":","_");
//		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report"+time+".html");
//		spark.config().setDocumentTitle("CRM testsuite results");
//		spark.config().setReportName("crm report");
//		spark.config().setTheme(Theme.STANDARD);
//		
//		report=new ExtentReports();
//		report.attachReporter(spark);
//		report.setSystemInfo("os","windows-10");
//		report.setSystemInfo("BROWSER","CHROME-100");
//		
//	}
//	
//	public void onTestStart(ITestResult result)
//	{
//		System.out.println("==>"+result.getMethod().getMethodName()+"===>END===>");
//		test = report.createTest(result.getMethod().getMethodName());
//		UtilityClassObject.setTest(test);
//		test.log(Status.INFO,result.getMethod().getMethodName()+"====>Started==>");
//	}
//	public void onTestFailure(ITestResult result)
//	{
//		String testName=result.getMethod().getMethodName();
//		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;//1st step
//		  File temp=ts.getScreenshotAs(OutputType.FILE);//2nd step
//		  String time=new Date().toString().replace(" ","_").replace(":","_");
//		  String filepath = ts.getScreenshotAs(OutputType.BASE64);
//		  test.addScreenCaptureFromBase64String(filepath,testName+"_"+ time);
//		  test.log(Status.FAIL,result.getMethod().getMethodName()+"==>Failed<==");
//	}
//	public void onFinish(ISuite suite)
//	{
//		System.out.println("Report backup");
//		report.flush();
//	}
//	public void onTestSkipped(ITestResult result)
//	{
//		
//	}
//	
//	public void onTestFailedButWithinSuccessPercentage(ITestResult result)
//	{
//		
//	}

