package com.example.saucelabsdemo.UITest;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.BrowserType.LaunchOptions;

public class UiTestE2E {
    Playwright playwright;
    BrowserType browserType;
    Browser browser;
    BrowserContext browserContext;
    Page page;

    @BeforeTest
    public void setUp(){
        playwright = Playwright.create();
        browserType = playwright.chromium();
        browser = browserType.launch(new LaunchOptions().setHeadless(false));
        browserContext = browser.newContext();
        page = browserContext.newPage();

    }

    @Test
    public void placeOrder(){
        
        page.navigate("https://www.saucedemo.com/");
        page.getByPlaceholder("Username").fill("standard_user");
        page.getByPlaceholder("Password").fill("secret_sauce");
        page.locator("#login-button").click();
        page.waitForSelector("//div[@class='inventory_item'][1]/div/div/a");
        Assert.assertTrue(page.getByText("Sauce Labs Fleece Jacket").isVisible());
        String firstItem = page.locator("//div[@class='inventory_item'][1]/div/div/a").textContent().trim();
        System.out.println(firstItem);
        page.locator("//div[@class='inventory_item'][1]/div[2]/div[2]/button").click();
        page.locator("//a[@class='shopping_cart_link']").click();
        String itemInCart = page.locator("//div[@class='inventory_item_name']").textContent().trim();
        Locator addedItem = page.locator("//div[@class='inventory_item_name']");
        System.out.println(itemInCart);
        Assert.assertEquals(firstItem,itemInCart);
        page.locator("#checkout").click();
        page.getByPlaceholder("First Name").fill("Test");
        page.getByPlaceholder("Last Name").fill("User");
        page.getByPlaceholder("Zip/Postal Code").fill("111111");
        page.locator("#continue").click();
        page.waitForSelector("//div[@data-test='payment-info-value']");
        Assert.assertTrue(page.locator("//div[@data-test='payment-info-value']").isVisible());
        Assert.assertTrue(page.locator("//div[@data-test='shipping-info-value']").isVisible());
        Assert.assertTrue(page.locator("//div[@data-test='total-label']").isVisible());
        String paymentInfo = page.locator("//div[@data-test='payment-info-value']").textContent();
        String shippingInfo = page.locator("//div[@data-test='shipping-info-value']").textContent();
        String totalLabel = page.locator("//div[@data-test='total-label']").textContent();
        System.out.println(paymentInfo+" | "+shippingInfo+" | "+totalLabel);
        page.locator("//button[@data-test='finish']").click();
        String successMessage = page.locator("//h2[@data-test='complete-header']").textContent();
        Assert.assertEquals(successMessage,"Thank you for your order!");
        //page.locator("//button[@class='btn btn_secondary btn_small cart_button']").click();
        //Assert.assertFalse(addedItem.isVisible());        
    }   
}
