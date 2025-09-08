package com.example.base;

import com.example.config.ConfigReader;
import com.example.driver.DriverFactory;
import com.example.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {
    protected WebDriver driver;

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional String browser) {
        String choice = System.getProperty("browser", browser != null ? browser : ConfigReader.get("browser"));
        driver = DriverFactory.createInstance(choice);
        DriverManager.setDriver(driver);
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("base.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
