package com.uas.testing.otomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    By firstItemTitle = By.xpath("//tbody/tr[1]/td[2]");
    By placeOrderBtn = By.xpath("//button[text()='Place Order']");
    By totalLabel = By.id("totalm");

    // Form
    By nameInput = By.id("name");
    By creditCardInput = By.id("card");
    By purchaseBtn = By.xpath("//button[text()='Purchase']");
    By closeFormBtn = By.xpath("//div[@id='orderModal']//button[text()='Close']");

    By thankYouMessage = By.xpath("//h2[text()='Thank you for your purchase!']");
    By okButton = By.xpath("//button[text()='OK']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getFirstItemName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstItemTitle)).getText();
    }

    public void clickPlaceOrder() {
        driver.findElement(placeOrderBtn).click();
    }

    public boolean isModalOpen() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalLabel)).isDisplayed();
    }

    public void fillCheckoutForm(String name, String card) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        driver.findElement(creditCardInput).sendKeys(card);
    }

    public void clickPurchase() {
        driver.findElement(purchaseBtn).click();
    }

    public void closeForm() {
        // Klik tombol close jika perlu membatalkan form (untuk tes negatif)
        driver.findElement(closeFormBtn).click();
    }

    public boolean isTransactionSuccess() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(thankYouMessage)).isDisplayed();
    }

    public void closeConfirmation() {
        driver.findElement(okButton).click();
    }
}