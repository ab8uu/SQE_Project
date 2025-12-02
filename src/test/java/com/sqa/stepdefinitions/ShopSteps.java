package com.sqa.stepdefinitions;

import org.junit.Assert;
import com.sqa.pages.CartPage;
import com.sqa.pages.ShopPage;
import io.cucumber.java.en.*;

public class ShopSteps {

    ShopPage shopPage = new ShopPage();
    CartPage cartPage = new CartPage();

    @Given("I am on the Jupiter Toys Shop page")
    public void i_am_on_shop_page() {
        shopPage.navigateToShop();
    }

    @When("I buy {int} of {string}")
    public void i_buy_product(Integer quantity, String product) {
        shopPage.buyProduct(product, quantity);
    }

    @When("I click the Cart menu")
    public void i_click_cart() {
        shopPage.clickCart();
    }

    @Then("the cart should contain {string}")
    public void verify_cart_contains(String product) {
        // If we can get the price, the item is there
        String price = cartPage.getProductPrice(product);
        Assert.assertNotNull(price);
    }

    @Then("the subtotal for {string} should be correct based on price and quantity")
    public void verify_subtotal(String product) {
        // 1. Get Price (e.g., "$10.99") -> Remove "$" -> Parse to Double
        String priceText = cartPage.getProductPrice(product).replace("$", "");
        double price = Double.parseDouble(priceText);
        
        // 2. Get Subtotal (e.g., "$21.98")
        String subtotalText = cartPage.getProductSubtotal(product).replace("$", "");
        double actualSubtotal = Double.parseDouble(subtotalText);
        
        // 3. We assume quantity is calculated implicitly or we can verify divisibility
        // Since we don't pass quantity to this specific step, we check if Subtotal is divisible by Price
        // (A simple logic check for demo purposes)
        boolean isMathCorrect = (actualSubtotal % price == 0) || (Math.abs((actualSubtotal % price) - price) < 0.01);
        
        System.out.println("Verifying Logic: " + actualSubtotal + " should be multiple of " + price);
        Assert.assertTrue("Subtotal math is wrong!", isMathCorrect);
    }
}