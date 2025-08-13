package com.utilities.newreporting;

import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.aventstack.extentreports.Status.*;


public class ExtentListeners implements ITestListener {

    public static ThreadLocal<ExtentTest> testReport = new ThreadLocal<ExtentTest>();
    public static Map<Long, ExtentTest> threadToExtentTestCases = new ConcurrentHashMap<Long, ExtentTest>();
    public static Map<Long, String> threadToClassName = new ConcurrentHashMap<Long, String>();
    ExtentTest extentTestMethod;



    public void onTestStart(ITestResult result) {
        String testMethodName = result.getMethod().getMethodName();
//        String testMethodDescription = result.getMethod().getDescription();

        extentTestMethod = ExtentManager.getTest(testMethodName,"");
        System.out.println("** " +threadToClassName.get(Thread.currentThread().getId()));

        extentTestMethod.assignCategory(threadToClassName.get(Thread.currentThread().getId()));
        threadToExtentTestCases.put(Thread.currentThread().getId(), extentTestMethod);
    }

    public void onTestSuccess(ITestResult result) {

        String testMethodDescription = result.getMethod().getDescription();
        ExtentTest extentTestMethod = threadToExtentTestCases.get(Thread.currentThread().getId());
        extentTestMethod.log(PASS,"Test Passed -> " +testMethodDescription);
    }

    public void onTestFailure(ITestResult result) {
        String testMethodDescription = result.getMethod().getDescription();
        extentTestMethod = threadToExtentTestCases.get(Thread.currentThread().getId());
        extentTestMethod.log(FAIL,"Test Failed -> " +testMethodDescription);
    }

    public void onTestSkipped(ITestResult result) {
        String testMethodDescription = result.getMethod().getDescription();
        extentTestMethod = threadToExtentTestCases.get(Thread.currentThread().getId());
        extentTestMethod.log(WARNING,"Test Skipped -> " +testMethodDescription);
    }


    public void onFinish(ITestContext context) {
        threadToClassName.remove(Thread.currentThread().getId());
    }

}