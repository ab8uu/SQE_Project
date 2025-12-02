package com.sqa.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.sqa.utils.PageDriver;

public class CartPage {
    WebDriver driver = PageDriver.getCurrentDriver();

    public String getProductSubtotal(String productName) {
        // Wait for cart to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("cart"));
        
        // Logic: Find row where cell text contains product name, then get the 4th cell (Subtotal)
        // XPath: //td[contains(text(), 'Stuffed Frog')]/../td[4]
        String xpath = "//td[contains(text(), '" + productName + "')]/../td[4]";
        
        WebElement subtotalCell = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        return subtotalCell.getText(); // Returns e.g., "$21.98"
    }

    public String getProductPrice(String productName) {
        String xpath = "//td[contains(text(), '" + productName + "')]/../td[2]";
        return driver.findElement(By.xpath(xpath)).getText();
    }
}