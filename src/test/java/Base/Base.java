package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Base {
	public static WebDriver d;
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports report;
		@BeforeTest
		public void load()
		{
			reporter =new ExtentSparkReporter("./Reports/testreport.html");
			reporter.config().setDocumentTitle("Automation Testing");
			reporter.config().setReportName("Function Testing");
			reporter.config().setTheme(Theme.DARK);
			report=new ExtentReports();
			report.attachReporter(reporter);   

			report.setSystemInfo("os","Windows 11");
			report.setSystemInfo("Tester_Name","Chinnu");
			report.setSystemInfo("Browser_Name", "Chrome");
			d=new ChromeDriver();
			d.get("https://automationexercise.com/login");
			d.manage().window().maximize();
			
		}
		
		@AfterTest
		public void close()
		{
			report.flush();
			d.quit();
		}
		
		

	}



