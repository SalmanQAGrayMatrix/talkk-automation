package com.talkk;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UniqueID {
    private WebDriver driver;

    // Locators (⚡ update with correct attributes from your app DOM)
    @FindBy(xpath = "//input[@type='text']")
    private WebElement uniqueIdInput;

    @FindBy(xpath = "//button[@type= \"submit\"]")
    private WebElement submitButton;

	/*
	 * @FindBy(id = "successMsg") private WebElement successMessage;
	 */

    // Constructor
    public UniqueID(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Actions
    public void enterUniqueId(String uniqueId) {
        uniqueIdInput.click();
        uniqueIdInput.sendKeys("talkklite");
    }

    public void clickSubmit() {
        submitButton.click();
    }

    // Validation
    /*public boolean isUniqueIdSubmitted() {
        // Example: check if success message is displayed
        return successMessage.isDisplayed();*/
    }

