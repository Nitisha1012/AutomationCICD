package AdminLogin;

import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	

public static ExtentReports getreportobject() {
		
	   /* For Extent report Need to create the object of ExtendReports,ExtentSparkReporter
	    Extent report: To collect and manage test data
	    ExtentSparkReporter: To display that data in a report*/
		
		String path = System.getProperty("user.dir")+"//Reports//index.html";
		ExtentSparkReporter report = new ExtentSparkReporter(path);
		report.config().setReportName("Book Task admin Automation");
		report.config().setDocumentTitle("Test Results");
		
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(report);
		extent.setSystemInfo("Tester", "Nitisha");
		
		return extent;
		
	}

}
