package basepkg;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import org.testng.annotations.BeforeClass;

import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseNaukri {
	public static WebDriver driver;
	public ExtentReports extent;
	public ExtentTest test;

@BeforeTest
	
	public void extentreport() {
	ExtentSparkReporter reporter=new ExtentSparkReporter("./ReportProject/Naukri.html") ;
		extent=new ExtentReports();
		
		extent.attachReporter(reporter);
		extent.setSystemInfo("host name", "local host");
		extent.setSystemInfo("os", "windows11");
		extent.setSystemInfo("tester name", "Shion");
		extent.setSystemInfo("browsername", "chrome");
}

	@BeforeClass
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=11496&wExp=N&URL=https://www.naukri.com/mnjuser/homepage");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		
	}
	
	}

