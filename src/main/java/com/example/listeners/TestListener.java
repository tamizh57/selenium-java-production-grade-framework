package com.example.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.example.reports.ExtentManager;
import com.example.reports.ExtentTestManager;
import com.example.utils.ScreenshotUtil;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final ExtentReports extent = ExtentManager.getInstance(System.getProperty("report.path", "target/extent-report/"));

    @Override
    public void onStart(ITestContext context) {
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        ExtentTestManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().pass("Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshot = ScreenshotUtil.takeScreenshot(result.getMethod().getMethodName());
        ExtentTestManager.getTest().fail(result.getThrowable());
        if (screenshot != null) {
            try {
                ExtentTestManager.getTest().addScreenCaptureFromPath(screenshot);
            } catch (Exception ignored) {
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTestManager.getTest().skip("Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
