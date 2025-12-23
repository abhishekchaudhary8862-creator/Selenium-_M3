package GenericUtility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import BaseClassUtility.BaseClass;

public class ListernerUtility implements ISuiteListener, ITestListener {
    
	public static ExtentTest test;
	public ExtentReports reoort;
	
	@Override
	public void onTestStart(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		//Reporter.log(testname + ": Test Execution Started", true);
		//new Date().toString().replace("", "_").replace("","_")
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		Reporter.log(testname + ": Test Execution Success", true);

	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		Reporter.log(testname + ": Test Execution failed", true);

		TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshots/" + testname + ".png");
		try {
			FileUtils.copyFile(src, dest);
		} catch (IOException e) {
			Reporter.log("failed" + testname + "screenshot not captured", true);
		}

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		Reporter.log(testname + ": Test Execution skipped", true);

	}

	@Override
	public void onStart(ISuite suite) {
		Reporter.log("Suiete Execution started -Adv REport configuation", true);

	}

	@Override
	public void onFinish(ISuite suite) {
		Reporter.log("Suiete Execution failed -Adv REport configuation", true);
		//configure of advance report
		ExtentSparkReporter spark= new ExtentSparkReporter("./AdvanceReports/Report1.html");
		spark.config().setDocumentTitle("VtigerContactAndOrgReports");
		spark.config().setReportName("Contact_Org");
		//spark.config().sett
		
		
		
		
		
		

	}

}
