package Testngpractice;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.reporter.*;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class ListenerImplementation implements ITestListener{
ExtentSparkReporter extentSparkReporter;
ExtentReports extentReports;
ExtentTest extentTest;
	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest=extentReports.createTest(result.getMethod().getMethodName());
		extentTest.log(Status.PASS, "passed");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		extentTest=extentReports.createTest(result.getMethod().getMethodName());
		extentTest.log(Status.FAIL, "failed");
	}

	@Override
	public void onStart(ITestContext context) {
		
		extentSparkReporter= new ExtentSparkReporter("D:\\jsondata/"+context.getClass().toString()+".html");
		extentSparkReporter.config().setTheme(Theme.DARK);
		extentReports=new ExtentReports ();
		extentReports.attachReporter(extentSparkReporter);
		
		
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		extentReports.flush();
		try {
			Desktop.getDesktop().browse(new File ("D:\\jsondata/"+context.getClass().toString()+".html").toURI());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
