package com.example.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement loginBtn;

    public void login(String user, String pass) {
        wait.visibilityOf(usernameInput).sendKeys(user);
        passwordInput.sendKeys(pass);
        loginBtn.click();
    }
}
