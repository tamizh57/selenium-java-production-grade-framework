package com.example.tests;

import com.example.base.BaseTest;
import com.example.pages.LoginPage;
import com.example.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.example.listeners.TestListener;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    @Test(retryAnalyzer = com.example.retry.RetryAnalyzer.class)
    public void loginShouldSucceed() {
        LoginPage login = new LoginPage();
        login.login("user@example.com", "password");
        HomePage home = new HomePage();
        String welcome = home.getWelcomeText();
        Assert.assertTrue(welcome.contains("Welcome"), "Welcome text not found");
    }
}
