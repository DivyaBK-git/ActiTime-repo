package com.actitime.generic;

import java.io.File;
import java.time.LocalDateTime;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenerImplementation extends BaseClass implements ITestListener{

	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getName();
		Reporter.log(name+"has been passed", true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		String timeStamp=LocalDateTime.now().toString().replace(":", "-");
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new  File("./screenshots/"+name+timeStamp+".png");
		try {
			FileUtils.copyFile(src, dest);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String name = result.getName();
		Reporter.log(name+"has been skipped", true);
	}
}
