package com.example.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extent;

    public synchronized static ExtentReports getInstance(String basePath) {
        if (extent == null) {
            String path = (basePath == null || basePath.isEmpty()) ? "target/extent-report/" : basePath;
            ExtentSparkReporter spark = new ExtentSparkReporter(path + "index.html");
            spark.config().setDocumentTitle("Automation Report");
            spark.config().setReportName("Selenium Test Suite");
            spark.config().setTheme(Theme.STANDARD);
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }
}
