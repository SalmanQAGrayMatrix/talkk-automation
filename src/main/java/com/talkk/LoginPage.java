package com.talkk;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;

    // Locators (update ids/xpaths/css according to your DOM)
    @FindBy(xpath = "//input[@name= 'email']")
    private WebElement usernameField;

    @FindBy(xpath = "//input[@name= 'password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type = 'submit']")
    private WebElement loginButton;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Actions
    public void enterUsername(String username) {
        usernameField.click();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.click();
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    // Validation
	/*
	 * public boolean isLoginSuccessful() { // Example: check URL or dashboard
	 * element return driver.getCurrentUrl().contains("dashboard"); }
	 */
}
