package com.example.driver;

import com.example.config.ConfigReader;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class CapabilitiesFactory {

    public static ChromeOptions chromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        if (ConfigReader.getBool("headless", false)) {
            options.addArguments("--headless=new");
        }
        String d = System.getProperty("download.dir");
        if (d != null && !d.isEmpty()) {
            options.addArguments("--disable-popup-blocking");
        }
        return options;
    }

    public static FirefoxOptions firefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        if (ConfigReader.getBool("headless", false)) {
            options.addArguments("-headless");
        }
        return options;
    }
}
