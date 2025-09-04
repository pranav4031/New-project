package com.swaglab.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class AllReports {
	
	public static void main(String[] args) {
		
		ExtentReports extent = new ExtentReports(); 
		ExtentSparkReporter sparkreporter = new ExtentSparkReporter("C:\\eclipse-workplace\\New POM Project\\SwagLabs\\sparkreport.html");
		extent.attachReporter(sparkreporter);
		
		
		
		
		
		
		
		
		
		
		extent.flush();
	}

}
