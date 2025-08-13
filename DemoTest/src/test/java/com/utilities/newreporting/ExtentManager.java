package com.utilities.newreporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;



public class ExtentManager  {

    public static ExtentReports extent;
    public static Map<Long, String> threadToExtentTestMap = new HashMap<>();
    public static String reportFilePath, reportFileName, screenShotPath;
    static WebDriver driver;
    public static Map<String, ExtentTest> nameToTestMap = new HashMap<>();



    static String dateAndTime = new CustomAssert().getTime();
    public static String folderName = "Extent_" + dateAndTime.toString().replace(":", "_").replace(" ", "_").replace(".","_");
    static String fileName1 = folderName + "\\NewExtentReport.html";




    public static ExtentReports createInstance() {

    	String fileName = System.getProperty("user.dir") + "\\target\\NewExtentReports3\\" + fileName1;
		System.out.println(fileName);
		try {
			
			ExtentSparkReporter htmlReporter = new ExtentSparkReporter(fileName);
			
//          String timeStamp = now("dd_MMM_yyyy_hh_mm_ss");
//          reportFilePath = System.getProperty("user.dir") + "/target/customReport/" + timeStamp;
//          reportFileName = reportFilePath + "/DetailedExecutionReport.html";
//          screenShotPath = reportFilePath + "/screenshots/";

			htmlReporter.config().setTheme(Theme.STANDARD);
			htmlReporter.config().setDocumentTitle(fileName);
			htmlReporter.config().setEncoding("utf-8");
			htmlReporter.config().setReportName(fileName);

			extent = new ExtentReports();
			extent.attachReporter(htmlReporter);
			extent.setSystemInfo("Automation Tester", "Abiansh ");
			extent.setSystemInfo("Organization", "Infibeam Avenues");
			extent.setSystemInfo("Build no", "CCAV-MARS_");
			extent.setReportUsesManualConfiguration(false);
		} catch (Exception e) {
			e.printStackTrace();
		}

        

        return extent;
    }

    public static String screenshotPath;
    public static String screenshotName;


    public static String captureScreenshot_altMethod() {

        String screenshotName = now("dd_MMM_yyyy_hh_mm_ss_SSS") + ".jpg";
        String imagePath = System.getProperty("user.dir") + "\\target\\NewExtentReports\\" + folderName + "\\" + screenshotName;
        try {
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File tempFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            File objDestination = new File(imagePath);
            FileUtils.copyFile(tempFile, objDestination);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return screenshotName;
    }


    public static String takeScreenShot() {
        String imageName = now("dd_MMM_yyyy_hh_mm_ss_SSS") + ".jpg";
        String imagePath = screenShotPath + imageName;
        try {
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File tempFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            File objDestination = new File(imagePath);
            FileUtils.copyFile(tempFile, objDestination);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "screenshots/" + imageName;
    }

 


    public synchronized static ExtentReports getExtentReport() {
        if(extent == null){
        	extent = createInstance();
        }
        return extent;
    }

    public static String now(String dateFormat) {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
        return sdf.format(cal.getTime());
    }

    public static ExtentTest createTest(String testName) {
        // Assuming `extent` is your ExtentReports instance
        return extent.createTest(testName);
    }

    public synchronized static ExtentTest getTest(String testName, String testDescription) {
        if (!nameToTestMap.containsKey(testName)) {
            Long threadID = Thread.currentThread().getId();
            System.out.println(threadID);
            ExtentTest extentTest = getExtentReport().createTest(testName, testDescription);
            nameToTestMap.put(testName, extentTest);
            threadToExtentTestMap.put(threadID, testName);
            System.out.println("Created new ExtentTest for: " + testName);
        }
        return nameToTestMap.get(testName);
    }

    public synchronized static void closeReport() {
//        if (getExtentReport() != null) {
//            getExtentReport().flush();
//        }
    	extent.flush();
    }
}
