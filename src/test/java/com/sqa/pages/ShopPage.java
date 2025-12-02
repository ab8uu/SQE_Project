package com.sqa.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.sqa.utils.PageDriver;

public class ShopPage {
    
    WebDriver driver = PageDriver.getCurrentDriver();

    // Locators
    By shopMenu = By.linkText("Shop");
    
    // FIX: Changed from linkText to partialLinkText
    // This works even when the text changes to "Cart (1)", "Cart (5)", etc.
    By cartMenu = By.partialLinkText("Cart");
    
    By productTitle = By.className("product-title"); 
    
    public void navigateToShop() {
        driver.get("https://jupiter.cloud.planittesting.com/#/shop");
    }
    
    public void clickCart() {
        driver.findElement(cartMenu).click();
    }

    public void buyProduct(String productName, int quantity) {
        // Wait for products to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));

        // Locate the product container by iterating through list
        // XPath logic: Find the H4 title, go up to parent, then find the 'Buy' button inside
        String xpath = "//h4[text()='" + productName + "']/..//a[text()='Buy']";
        
        WebElement buyButton = driver.findElement(By.xpath(xpath));
        
        for(int i=0; i<quantity; i++) {
            buyButton.click();
            // Small wait to ensure the website registers the click animation
            try { Thread.sleep(200); } catch (InterruptedException e) {}
        }
    }
}