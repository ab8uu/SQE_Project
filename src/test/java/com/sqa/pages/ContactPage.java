package com.sqa.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.sqa.utils.PageDriver;

public class ContactPage {
    
    WebDriver driver = PageDriver.getCurrentDriver();

    // 1. Locators
    By contactMenu = By.linkText("Contact");
    By forenameInput = By.id("forename");
    By emailInput = By.id("email");
    By messageInput = By.id("message");
    By submitButton = By.linkText("Submit");
    
    // Note: We look for the green alert box
    By successMessage = By.className("alert-success");

    // 2. Actions
    public void navigateToContactPage() {
        driver.get("https://jupiter.cloud.planittesting.com/");
        driver.findElement(contactMenu).click();
    }

    public void fillForm(String name, String email, String message) {
        // Wait for the form to be ready before typing
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(forenameInput));
        
        driver.findElement(forenameInput).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(messageInput).sendKeys(message);
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }
    
    public String getSuccessMessage() {
        // FIX: Explicit Wait
        // This tells Java to pause (up to 30 seconds) until the success message appears
        // This handles the loading spinner that was causing your crash.
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
        return element.getText();
    }
}