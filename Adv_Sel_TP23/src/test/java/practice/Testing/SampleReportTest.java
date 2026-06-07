
package practice.Testing;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReportTest {
	ExtentReports report;
	@BeforeSuite
	public void configBS()
	{
		//spark report config
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report.html");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		
		//add env information & create test
	 report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("BROWSER", "CHROME-10");	
	}
	
	@AfterSuite
	public void configAS()
	{
		report.flush();//backup
	}
@Test
public void createConatctTest()
{
	WebDriver driver=new ChromeDriver();
	driver.get("http://localhost:8888");
	
	
	TakesScreenshot eDriver=(TakesScreenshot)driver;
	String filePath = eDriver.getScreenshotAs(OutputType.BASE64);
	
	ExtentTest test=report.createTest("createContactTest");
	
	test.log(Status.INFO, "login to app");
	test.log(Status.INFO, "naviagte to create page");
	test.log(Status.INFO, "create contcat");

	/*
	 * Assert.fail(); test.log(Status.FAIL, " contcat is created");
	 * test.addScreenCaptureFromBase64String(filePath, "ErrorFile");
	 */
	 
	if("HDF".equals("HDFC"))
	{
		test.log(Status.PASS, " contcat is created");
		
	}
	else
	{
		test.addScreenCaptureFromBase64String(filePath, "ErrorFile");

	}
	driver.quit();
	
}
/*
 * @Test public void createConatctWithOrgTest() {
 * 
 * 
 * ExtentTest test=report.createTest("createConatctWithOrgTest");
 * test.log(Status.INFO, "login to app"); test.log(Status.INFO,
 * "naviagte to create page"); test.log(Status.INFO, "create contcat");
 * 
 * if("HDFC".equals("HDFC")) { test.log(Status.PASS, " contcat is created"); }
 * else { test.log(Status.FAIL, "contcat is not created");
 * 
 * }
 * 
 * }
 * 
 * @Test public void createConatctWithPhnNoTest() {
 * 
 * 
 * ExtentTest test=report.createTest("createConatctWithPhnNoTest");
 * test.log(Status.INFO, "login to app"); test.log(Status.INFO,
 * "naviagte to create page"); test.log(Status.INFO, "create contcat");
 * 
 * if("HDFC".equals("HDFC")) { test.log(Status.PASS, " contcat is created"); }
 * else { test.log(Status.FAIL, "contcat is not created");
 * 
 * }
 * 
 * }
 */
}
