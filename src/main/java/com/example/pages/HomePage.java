package com.example.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(css = "#welcome")
    private WebElement welcome;

    public String getWelcomeText() {
        return wait.visibilityOf(welcome).getText();
    }
}
