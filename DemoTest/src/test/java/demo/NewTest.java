package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.utilities.newreporting.CustomAssert;
import com.utilities.newreporting.ExtentListeners;
import com.utilities.newreporting.ExtentManager;

import io.github.bonigarcia.wdm.WebDriverManager;

public class NewTest {

	WebDriver driver;
	public static CustomAssert customAssert;
	protected String testScriptName = null;
	String suiteName;
	static ExtentManager extentManager;
	String customAttributeExtent;

	@BeforeMethod
	public void lunchBrowser() {
		WebDriverManager.chromedriver().setup();
		System.setProperty("webdriver.chrome.driver",
				"D:\\Workspace\\DemoTest\\src\\test\\resources\\webdriver\\chromedriver.exe");
		driver = new ChromeDriver();
	}
	
	@BeforeClass
	public void setup() {
		testScriptName = this.getClass().getSimpleName();

		ExtentListeners.threadToClassName.put(Thread.currentThread().getId(), testScriptName);
	}

	@BeforeMethod(alwaysRun = true)
	public void captureConfigDetails(ITestContext testContext) {

		// Need to work here
		customAttributeExtent = "Web";
		testContext.setAttribute("customAttributeExtent", customAttributeExtent);

		// Capture Test info
		TestCaseDetails testCaseDetails = new TestCaseDetails();
	}

	@Test
	public void check() throws InterruptedException {

		System.out.println("inside entered");
		ExtentTest extentTestCase = ExtentListeners.threadToExtentTestCases.get(Thread.currentThread().getId());
		driver.get("https://www.google.co.in/");
		driver.manage().window().maximize();
		extentTestCase.info("TC_194");
		customAssert.assertEquals("53965-1", "53965-1");
		ExtentManager.closeReport();
//		test = extent.createTest("Test Report Creation", "Testing report generation");
//        test.pass("Report generation test passed");
//        extent.flush();

	}

	@AfterMethod(alwaysRun = true)
	public void tearDown(ITestResult result) {

		try {
			Thread.sleep(5000);
			driver.quit();
			//extentManager.flush();
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
//		try {
//			if (result.getStatus() == ITestResult.SUCCESS) {
//                test.pass("Test Passed: " + result.getName());
//            } else if (result.getStatus() == ITestResult.FAILURE) {
//                test.fail("Test Failed: " + result.getName() + " - " + result.getThrowable());
//            }
//            // Consider using WebDriverWait instead of Thread.sleep
//            driver.quit();
//            extent.flush(); // Flush the reports after closing the driver
//        } catch (Exception e) {
//            // Log the exception instead of throwing a new one
//            e.printStackTrace();
//        }

	}


}
