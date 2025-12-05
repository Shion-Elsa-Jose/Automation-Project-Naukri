package testpkg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import basepkg.BaseNaukri;
import pagepkg.NaukriPage;
import utilpkg.ExcelUtil;

public class NaukriTest extends BaseNaukri {
	@Test
	public void testlogin() throws InterruptedException, AWTException {
		NaukriPage p1=new NaukriPage(driver);
		
		String x1="C:\\Testing\\NaukriData.xlsx";
		String Sheet="Sheet1";
		int rowCount=ExcelUtil.getRowCount(x1, Sheet);
		for(int i=1;i<=rowCount;i++) {
		
			
			String Fullname=ExcelUtil.getCellValue(x1, Sheet, i, 0);
			System.out.println("fullname----------"+Fullname);
			
			String email=ExcelUtil.getCellValue(x1, Sheet, i, 1);
			System.out.println("email---------"+email);
			
			String password=ExcelUtil.getCellValue(x1, Sheet, i, 2);
			System.out.println("password---------"+password);
			
			String number=ExcelUtil.getCellValue(x1, Sheet, i, 3);
			System.out.println("number----------"+number);
			
			p1.setvalues(Fullname, email, number, password);
			p1.login();
			}
			p1.fileupload();
			
			Thread.sleep(3000);
			
			StringSelection ss =new StringSelection("C:\\Users\\HP\\Downloads\\Shion-Elsa-Jose-FlowCV-Resume-20250109.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
			Robot robo=new Robot();
			robo.keyPress(KeyEvent.VK_CONTROL);
			robo.keyPress(KeyEvent.VK_V);
			robo.keyRelease(KeyEvent.VK_CONTROL);
			robo.keyRelease(KeyEvent.VK_V);
			
			robo.delay(3000);
			robo.keyPress(KeyEvent.VK_ENTER);
			robo.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(3000);
			
			//-----TITLE VERIFICATION-----
			ExtentTest titleTest = extent.createTest("Title Verification");
		    try {
		        String actualTitle = p1.getTitle();
		        String expectedTitle = "Register on Naukri.com";
		        Assert.assertTrue(actualTitle.contains("Naukri"));
		        titleTest.pass("Title verified successfully: " + actualTitle);
		    } catch (AssertionError e) {
		        titleTest.fail("Title verification failed: " + e.getMessage());
		        throw e; // so that TestNG also marks it as failed
		    }

			// ----- LOGO VERIFICATION -----
		    ExtentTest logoTest = extent.createTest("Logo Verification");
		    try {
		        Assert.assertTrue(p1.islogodisplayed(), "Logo is not displayed");
		        logoTest.pass("Logo is displayed successfully");
		    } catch (AssertionError e) {
		        logoTest.fail("Logo verification failed: " + e.getMessage());
		        throw e;
		    }
		}
	}


