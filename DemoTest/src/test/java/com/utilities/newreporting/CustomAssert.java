package com.utilities.newreporting;

import com.aventstack.extentreports.MediaEntityBuilder;
import static com.aventstack.extentreports.Status.FAIL;
import static com.aventstack.extentreports.Status.PASS;
import static com.utilities.newreporting.ExtentListeners.threadToExtentTestCases;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.asserts.IAssert;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;


public class CustomAssert extends SoftAssert {
	WebDriver driver;
	
	
	public String getTime() {
		String strDate = new String();
		SimpleDateFormat sdfDate;
		
			sdfDate = new SimpleDateFormat("YYYY-MM-dd hh:mm");
			Date dtNow = new Date();
			strDate = sdfDate.format(dtNow);
			return strDate;
	}

    @Override
    public void onAssertSuccess(IAssert<?> assertCommand) {
        String msg = assertCommand.getMessage();
        Reporter.log(getTime() + ": Assertion Passed... " + msg, true);


			threadToExtentTestCases.get(Thread.currentThread().getId()).log(PASS, msg,
					MediaEntityBuilder.createScreenCaptureFromPath(ExtentManager.captureScreenshot_altMethod()).build());
		
        

//        if (msg.contains("DB") || msg.contains("Email")) {
//            threadToExtentTestCases.get(Thread.currentThread().getId()).log(PASS, msg);
//        } else {
//            threadToExtentTestCases.get(Thread.currentThread().getId()).log(PASS, msg, MediaEntityBuilder.createScreenCaptureFromPath(ExtentManager.captureScreenshot_altMethod()).build());
//        }
    }

    @Override
    public void onAssertFailure(IAssert<?> assertCommand, AssertionError ex) {

        String msg = assertCommand.getMessage().replaceAll(" is ", " is not ").replaceAll(" are ", " are not ");
        Reporter.log(getTime() + ": Assertion Failed... " + msg + "FAILURE: Actual result is not as expected.", true);

        String errorMsg = ex.getMessage();


			threadToExtentTestCases.get(Thread.currentThread().getId()).log(FAIL, "Msg: "+ msg + "and Error: " + errorMsg, MediaEntityBuilder.createScreenCaptureFromPath(ExtentManager.captureScreenshot_altMethod()).build());
		


//        if (msg.contains("DB") || msg.contains("Email") || msg.contains("API")) {
//            threadToExtentTestCases.get(Thread.currentThread().getId()).log(FAIL, msg);
//        } else {
//            threadToExtentTestCases.get(Thread.currentThread().getId()).log(FAIL, msg, MediaEntityBuilder.createScreenCaptureFromPath(ExtentManager.captureScreenshot_altMethod()).build());
//        }
    }

}
